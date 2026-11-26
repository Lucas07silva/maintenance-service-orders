import { useCallback, useEffect, useMemo, useState, type FormEvent, type ReactNode } from 'react'
import { NavLink, Route, Routes, useLocation, useNavigate } from 'react-router-dom'
import {
  Activity, AlertTriangle, ArrowDownRight, ArrowUpRight, Bell, Box, BriefcaseBusiness,
  CalendarDays, CheckCircle2, ChevronDown, ClipboardList, Clock3, Command, Cpu, LayoutDashboard,
  Menu, Package, Plus, Search, Settings2, ShieldCheck, Users, Wrench, X, Pencil, Trash2,
  RefreshCw, CircleHelp, LogOut, Filter, MoreHorizontal, ExternalLink, TrendingUp, HardDrive,
  ClipboardCheck, CircleDot, CalendarClock, FileText
} from 'lucide-react'
import { Bar, BarChart, CartesianGrid, ResponsiveContainer, Tooltip, XAxis, YAxis } from 'recharts'
import { api, deleteResource, endpoints, getErrorMessage, listResource, saveResource, type Entity } from './api'

type ResourceKey = 'equipamentos' | 'tecnicos' | 'pecas' | 'ordens'
type ResourceConfig = { key: ResourceKey; title: string; singular: string; path: string; icon: any; description: string }
const resources: ResourceConfig[] = [
  { key: 'equipamentos', title: 'Equipamentos', singular: 'Equipamento', path: endpoints.equipamentos, icon: Cpu, description: 'Cadastro e acompanhamento dos ativos' },
  { key: 'tecnicos', title: 'Técnicos', singular: 'Técnico', path: endpoints.tecnicos, icon: Users, description: 'Equipe responsável pelas manutenções' },
  { key: 'pecas', title: 'Peças e estoque', singular: 'Peça', path: endpoints.pecas, icon: Package, description: 'Materiais, custos e níveis de estoque' },
  { key: 'ordens', title: 'Ordens de serviço', singular: 'Ordem de serviço', path: endpoints.ordens, icon: ClipboardList, description: 'Abertura e acompanhamento de serviços' }
]
const navItems = [
  { to: '/', label: 'Visão geral', icon: LayoutDashboard, end: true },
  { to: '/ordens', label: 'Ordens de serviço', icon: ClipboardList },
  { to: '/equipamentos', label: 'Equipamentos', icon: Cpu },
  { to: '/tecnicos', label: 'Técnicos', icon: Users },
  { to: '/pecas', label: 'Peças e estoque', icon: Package }
]
const futureItems = [
  { label: 'Empresas', icon: BriefcaseBusiness }, { label: 'Setores', icon: Box },
  { label: 'Fornecedores', icon: Package }, { label: 'Inspeções', icon: ClipboardCheck },
  { label: 'Planos de manutenção', icon: CalendarClock }, { label: 'Histórico', icon: FileText }
]
const money = (v: any) => Number(v || 0).toLocaleString('pt-BR', { style: 'currency', currency: 'BRL' })
const date = (v: any) => v ? new Date(v).toLocaleDateString('pt-BR') : '—'
const time = (v: any) => v ? new Date(v).toLocaleString('pt-BR', { dateStyle: 'short', timeStyle: 'short' }) : '—'
const nestedName = (v: any, fields = ['name', 'code', 'assetCode']) => {
  if (!v) return '—'
  if (typeof v === 'string') return v
  return fields.map(k => v[k]).find(Boolean) || v.id || '—'
}
const statusTone = (status: string) => {
  const s = (status || '').toUpperCase()
  if (['ATIVO','CONCLUIDA','CONCLUÍDA','FECHADA','FINALIZADA','DISPONIVEL','DISPONÍVEL'].includes(s)) return 'green'
  if (['ABERTA','EM_ANDAMENTO','EM ANDAMENTO','PENDENTE','MEDIA','MÉDIA'].includes(s)) return 'blue'
  if (['INATIVO','CANCELADA','CANCELADO','INDISPONIVEL','INDISPONÍVEL'].includes(s)) return 'gray'
  if (['CRITICA','CRÍTICA','ALTA','ATRASADA','BAIXO'].includes(s)) return 'red'
  return 'amber'
}
function Badge({ children, tone }: { children: ReactNode; tone?: string }) { return <span className={`badge ${tone || statusTone(String(children))}`}>{children || 'Não informado'}</span> }
function PageTitle({ eyebrow, title, subtitle, action }: any) {
  return <div className="page-title"><div><div className="eyebrow">{eyebrow}</div><h1>{title}</h1><p>{subtitle}</p></div>{action}</div>
}
function App() {
  const [mobileOpen, setMobileOpen] = useState(false)
  const [apiOnline, setApiOnline] = useState<boolean | null>(null)
  const [refreshKey, setRefreshKey] = useState(0)
  const location = useLocation()
  const current = navItems.find(n => n.to === location.pathname)
  useEffect(() => { api.get('/api/equipamentos').then(() => setApiOnline(true)).catch(() => setApiOnline(false)) }, [refreshKey])
  const refresh = () => setRefreshKey(x => x + 1)
  return <div className="app-shell">
    <aside className={`sidebar ${mobileOpen ? 'open' : ''}`}>
      <div className="brand"><div className="brand-mark"><Wrench size={21}/></div><div><strong>Manutenção<span>.</span></strong><small>GESTÃO DE SERVIÇOS</small></div><button className="icon-button sidebar-close" onClick={() => setMobileOpen(false)}><X size={18}/></button></div>
      <div className="workspace"><div className="workspace-avatar">GM</div><div><b>Gestão de manutenção</b><small>Ambiente operacional</small></div><ChevronDown size={15}/></div>
      <div className="nav-caption">MENU PRINCIPAL</div>
      <nav className="main-nav">{navItems.map(item => <NavLink key={item.to} to={item.to} end={item.end} onClick={() => setMobileOpen(false)} className={({isActive}) => `nav-link ${isActive ? 'active' : ''}`}><item.icon size={18}/><span>{item.label}</span>{item.to === '/ordens' && <span className="nav-dot"/>}</NavLink>)}</nav>
      <div className="nav-caption secondary-caption">GESTÃO AVANÇADA</div>
      <div className="future-nav">{futureItems.map(item => <div className="nav-link disabled" key={item.label} title="Este módulo ainda não possui API no back-end"><item.icon size={18}/><span>{item.label}</span><span className="soon">EM BREVE</span></div>)}</div>
      <div className="sidebar-bottom"><div className="help-card"><div className="help-icon"><CircleHelp size={18}/></div><b>Precisa de ajuda?</b><p>Consulte o guia do sistema e as orientações de uso.</p><button onClick={() => window.open('/docs/GUIA-APRESENTACAO.md','_blank')}>Ver documentação <ExternalLink size={13}/></button></div><div className="profile"><div className="profile-avatar">TI</div><div><b>Administrador</b><small>Gestor do sistema</small></div><MoreHorizontal size={18}/></div></div>
    </aside>
    {mobileOpen && <div className="scrim" onClick={() => setMobileOpen(false)} />}
    <main className="main-area">
      <header className="topbar"><div className="topbar-left"><button className="icon-button mobile-menu" onClick={() => setMobileOpen(true)}><Menu/></button><span className="breadcrumb">Workspace <span>/</span> {current?.label || 'Visão geral'}</span></div><div className="topbar-right"><div className={`connection ${apiOnline ? 'connected' : apiOnline === false ? 'disconnected' : ''}`}><span/>{apiOnline === null ? 'Verificando API' : apiOnline ? 'API conectada' : 'API desconectada'}</div><button className="icon-button" title="Atualizar conexão" onClick={refresh}><RefreshCw size={17}/></button><button className="icon-button notification" title="Notificações"><Bell size={18}/><i/></button><div className="top-avatar">TI</div></div></header>
      <div className="content"><Routes>
        <Route path="/" element={<Dashboard refreshKey={refreshKey} onRefresh={refresh} />} />
        <Route path="/equipamentos" element={<ResourcePage config={resources[0]} refreshKey={refreshKey} onRefresh={refresh}/>} />
        <Route path="/tecnicos" element={<ResourcePage config={resources[1]} refreshKey={refreshKey} onRefresh={refresh}/>} />
        <Route path="/pecas" element={<ResourcePage config={resources[2]} refreshKey={refreshKey} onRefresh={refresh}/>} />
        <Route path="/ordens" element={<ResourcePage config={resources[3]} refreshKey={refreshKey} onRefresh={refresh}/>} />
        <Route path="*" element={<Dashboard refreshKey={refreshKey} onRefresh={refresh}/>} />
      </Routes><footer>© 2026 Sistema de Gerenciamento de Ordens de Serviço e Manutenção <span>•</span> Painel operacional</footer></div>
    </main>
  </div>
}

function Dashboard({ refreshKey, onRefresh }: { refreshKey: number; onRefresh: () => void }) {
  const [data, setData] = useState<Record<ResourceKey, Entity[]>>({ equipamentos: [], tecnicos: [], pecas: [], ordens: [] })
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const load = useCallback(async () => {
    setLoading(true); setError('')
    try {
      const entries = await Promise.all(Object.entries(resources).map(async ([, r]) => [r.key, await listResource(r.path)] as const))
      setData(Object.fromEntries(entries) as Record<ResourceKey, Entity[]>)
    } catch (e) { setError(getErrorMessage(e)) } finally { setLoading(false) }
  }, [])
  useEffect(() => { load() }, [load, refreshKey])
  const orders = data.ordens
  const openOrders = orders.filter(o => !['CONCLUIDA','CONCLUÍDA','FECHADA','CANCELADA','CANCELADO'].includes(String(o.status || '').toUpperCase()))
  const critical = orders.filter(o => ['ALTA','CRITICA','CRÍTICA'].includes(String(o.priority || '').toUpperCase()) && !['CONCLUIDA','FECHADA'].includes(String(o.status || '').toUpperCase()))
  const lowStock = data.pecas.filter(p => Number(p.stockQuantity || 0) <= Number(p.minimumStock || 0))
  const chartData = ['Jan','Fev','Mar','Abr','Mai','Jun'].map((m,i) => ({ month:m, ordens: Math.max(0, Math.round(orders.length * [0.35,0.5,0.42,0.72,0.58,1][i])) }))
  const recent = [...orders].sort((a,b) => new Date(b.openedAt || 0).getTime() - new Date(a.openedAt || 0).getTime()).slice(0,5)
  return <>
    <PageTitle eyebrow="PAINEL DE CONTROLE" title="Visão geral" subtitle="Acompanhe os indicadores e a operação de manutenção." action={<button className="btn btn-secondary" onClick={onRefresh}><RefreshCw size={16}/> Atualizar dados</button>}/>
    {error && <div className="alert error"><AlertTriangle size={18}/><div><b>Não foi possível carregar os dados.</b><span>{error}</span></div><button className="btn btn-small" onClick={load}>Tentar novamente</button></div>}
    <div className="welcome-strip"><div className="welcome-icon"><Activity size={20}/></div><div><b>Olá! Aqui está o resumo da operação.</b><span>Os indicadores abaixo são calculados com os registros retornados pela API.</span></div><div className="welcome-date"><CalendarDays size={15}/>{new Date().toLocaleDateString('pt-BR',{weekday:'long',day:'2-digit',month:'long'})}</div></div>
    <div className="stats-grid">
      <StatCard label="Ordens em aberto" value={loading?'—':openOrders.length} hint="Ordens ainda não finalizadas" icon={ClipboardList} color="blue" />
      <StatCard label="Equipamentos cadastrados" value={loading?'—':data.equipamentos.length} hint="Ativos registrados no sistema" icon={Cpu} color="violet"/>
      <StatCard label="Técnicos disponíveis" value={loading?'—':data.tecnicos.filter(t=>String(t.status).toUpperCase()==='ATIVO').length} hint="Com status ATIVO" icon={Users} color="green"/>
      <StatCard label="Peças com estoque baixo" value={loading?'—':lowStock.length} hint="Quantidade igual ou abaixo do mínimo" icon={Package} color="orange" alert={lowStock.length>0}/>
    </div>
    <div className="dashboard-grid">
      <section className="panel chart-panel"><div className="panel-heading"><div><h3>Movimentação de ordens</h3><p>Indicador ilustrativo com base no volume atual cadastrado</p></div><span className="select-like">Últimos 6 meses <ChevronDown size={14}/></span></div><div className="chart-area">{loading ? <div className="empty-inline">Carregando indicadores…</div> : <ResponsiveContainer width="100%" height="100%"><BarChart data={chartData} margin={{top:10,right:8,left:-20,bottom:0}}><CartesianGrid strokeDasharray="3 3" vertical={false} stroke="#edf0f5"/><XAxis dataKey="month" axisLine={false} tickLine={false} tick={{fill:'#8993a5',fontSize:12}}/><YAxis allowDecimals={false} axisLine={false} tickLine={false} tick={{fill:'#8993a5',fontSize:12}}/><Tooltip cursor={{fill:'#f4f7fc'}}/><Bar dataKey="ordens" name="Ordens" fill="#4778e8" radius={[6,6,0,0]} barSize={28}/></BarChart></ResponsiveContainer>}</div><div className="chart-foot"><span><i className="legend-dot"/> Volume cadastrado na amostra</span><span>Ordens totais: <b>{orders.length}</b></span></div></section>
      <section className="panel alerts-panel"><div className="panel-heading"><div><h3>Pontos de atenção</h3><p>Itens que merecem acompanhamento</p></div><span className="alert-count">{critical.length + lowStock.length}</span></div><div className="attention-list">
        <div className="attention-item"><div className="attention-icon red-bg"><AlertTriangle size={17}/></div><div><b>Ordens prioritárias</b><span>{critical.length} ordem(ns) com prioridade alta/crítica</span></div><Badge tone={critical.length?'red':'green'}>{critical.length}</Badge></div>
        <div className="attention-item"><div className="attention-icon orange-bg"><Package size={17}/></div><div><b>Estoque baixo</b><span>{lowStock.length} peça(s) no nível mínimo ou abaixo</span></div><Badge tone={lowStock.length?'amber':'green'}>{lowStock.length}</Badge></div>
        <div className="attention-item"><div className="attention-icon blue-bg"><Clock3 size={17}/></div><div><b>Ordens em andamento</b><span>{orders.filter(o=>String(o.status).toUpperCase().includes('ANDAMENTO')).length} serviço(s) em execução</span></div><Badge tone="blue">{orders.filter(o=>String(o.status).toUpperCase().includes('ANDAMENTO')).length}</Badge></div>
      </div></section>
    </div>
    <section className="panel recent-panel"><div className="panel-heading"><div><h3>Ordens de serviço recentes</h3><p>Últimas solicitações registradas na plataforma</p></div><a className="text-link" href="/ordens">Ver todas <ArrowUpRight size={15}/></a></div>
      <div className="table-wrap"><table><thead><tr><th>CÓDIGO</th><th>EQUIPAMENTO</th><th>TÉCNICO</th><th>ABERTURA</th><th>PRIORIDADE</th><th>STATUS</th></tr></thead><tbody>{recent.map(o=><tr key={o.id || o.code}><td><b className="code-cell">{o.code || '—'}</b></td><td>{nestedName(o.equipment,['name','assetCode'])}</td><td>{nestedName(o.technician)}</td><td>{date(o.openedAt)}</td><td><Badge>{o.priority || '—'}</Badge></td><td><Badge>{o.status || '—'}</Badge></td></tr>)}{!loading && !recent.length && <tr><td colSpan={6}><EmptyState icon={ClipboardList} title="Nenhuma ordem cadastrada" text="As ordens criadas aparecerão aqui."/></td></tr>}</tbody></table></div>
    </section>
  </>
}
function StatCard({label,value,hint,icon:Icon,color,alert}:any){return <div className="stat-card"><div className={`stat-icon ${color}`}><Icon size={19}/></div><div className="stat-label">{label}</div><div className="stat-value">{value}</div><div className={`stat-hint ${alert?'attention':''}`}>{alert?<AlertTriangle size={13}/>:<span className="hint-bullet"/>}{hint}</div></div>}

const field = (name:string,label:string,type='text',required=false,placeholder='') => ({name,label,type,required,placeholder})
function ResourcePage({config,refreshKey,onRefresh}:{config:ResourceConfig;refreshKey:number;onRefresh:()=>void}){
  const [items,setItems]=useState<Entity[]>([])
  const [equip,setEquip]=useState<Entity[]>([])
  const [tech,setTech]=useState<Entity[]>([])
  const [parts,setParts]=useState<Entity[]>([])
  const [loading,setLoading]=useState(true)
  const [error,setError]=useState('')
  const [query,setQuery]=useState('')
  const [modal,setModal]=useState(false)
  const [editing,setEditing]=useState<Entity|null>(null)
  const [saving,setSaving]=useState(false)
  const [deleting,setDeleting]=useState<string|null>(null)
  const [form,setForm]=useState<Entity>({})
  const [success,setSuccess]=useState('')
  const load=useCallback(async()=>{
    setLoading(true);setError('')
    try{
      const data=await listResource(config.path);setItems(data)
      if(config.key==='ordens'){
        const [e,t,p]=await Promise.all([listResource(endpoints.equipamentos),listResource(endpoints.tecnicos),listResource(endpoints.pecas)])
        setEquip(e);setTech(t);setParts(p)
      }
    }catch(e){setError(getErrorMessage(e))}finally{setLoading(false)}
  },[config])
  useEffect(()=>{load()},[load,refreshKey])
  const filtered=useMemo(()=>items.filter(item=>JSON.stringify(item).toLowerCase().includes(query.toLowerCase())),[items,query])
  const openNew=()=>{setEditing(null);setForm(defaultForm(config.key));setModal(true)}
  const openEdit=(item:Entity)=>{setEditing(item);setForm(toForm(config.key,item));setModal(true)}
  const submit=async(e:FormEvent)=>{e.preventDefault();setSaving(true);setError('');setSuccess('')
    try{const payload=buildPayload(config.key,form);await saveResource(config.path,{...payload,id:editing?.id});setModal(false);setSuccess(`${config.singular} ${editing?'atualizado':'cadastrado'} com sucesso.`);await load();onRefresh()}
    catch(err){setError(getErrorMessage(err))}finally{setSaving(false)}
  }
  const remove=async(item:Entity)=>{if(!item.id)return;if(!window.confirm(`Deseja realmente excluir ${item.code||item.name||item.assetCode||'este registro'}?`))return
    setDeleting(item.id);setError('');try{await deleteResource(config.path,item.id);setSuccess('Registro excluído com sucesso.');await load();onRefresh()}catch(e){setError(getErrorMessage(e))}finally{setDeleting(null)}
  }
  return <>
    <PageTitle eyebrow="CADASTROS E OPERAÇÃO" title={config.title} subtitle={config.description} action={<button className="btn btn-primary" onClick={openNew}><Plus size={17}/> Novo {config.singular}</button>}/>
    {error&&<div className="alert error"><AlertTriangle size={18}/><div><b>Não foi possível concluir a operação.</b><span>{error}</span></div><button className="icon-button" onClick={()=>setError('')}><X size={16}/></button></div>}
    {success&&<div className="alert success"><CheckCircle2 size={18}/><span>{success}</span><button className="icon-button" onClick={()=>setSuccess('')}><X size={16}/></button></div>}
    <div className="list-toolbar"><div className="search-box"><Search size={17}/><input value={query} onChange={e=>setQuery(e.target.value)} placeholder={`Buscar ${config.title.toLowerCase()}...`}/>{query&&<button onClick={()=>setQuery('')}><X size={14}/></button>}</div><div className="toolbar-actions"><span className="result-count">{filtered.length} registro(s)</span><button className="btn btn-secondary" onClick={load}><RefreshCw size={15}/> Atualizar</button></div></div>
    {loading?<div className="panel"><div className="loading-state"><span className="spinner"/>Carregando dados da API...</div></div>:error&&!items.length?<div className="panel"><EmptyState icon={CircleHelp} title="Não foi possível carregar os registros" text="Verifique a conexão com o back-end e tente novamente." action={<button className="btn btn-primary" onClick={load}>Tentar novamente</button>}/></div>:<div className="panel list-panel"><div className="table-wrap"><table><thead><tr>{headersFor(config.key).map(h=><th key={h}>{h}</th>)}<th className="actions-head">AÇÕES</th></tr></thead><tbody>{filtered.map(item=><tr key={item.id||item.code||item.name}>{renderCells(config.key,item)}<td><div className="row-actions"><button className="icon-button edit" title="Editar" onClick={()=>openEdit(item)}><Pencil size={16}/></button><button className="icon-button delete" title="Excluir" disabled={!item.id||deleting===item.id} onClick={()=>remove(item)}><Trash2 size={16}/></button></div></td></tr>)}</tbody></table>{!filtered.length&&<EmptyState icon={config.icon} title={query?'Nenhum resultado encontrado':'Nenhum registro cadastrado'} text={query?'Tente buscar por outro termo.':'Cadastre o primeiro item para começar.'} action={!query?<button className="btn btn-primary" onClick={openNew}><Plus size={16}/> Novo cadastro</button>:undefined}/>}</div></div>}
    <div className="list-footnote"><ShieldCheck size={15}/> Os dados exibidos são consultados diretamente na API do sistema.</div>
    {modal&&<Modal title={`${editing?'Editar':'Novo'} ${config.singular}`} subtitle="Preencha as informações do cadastro." onClose={()=>setModal(false)}><form onSubmit={submit}><FormFields config={config.key} form={form} setForm={setForm} equip={equip} tech={tech} parts={parts}/><div className="modal-actions"><button type="button" className="btn btn-secondary" onClick={()=>setModal(false)}>Cancelar</button><button className="btn btn-primary" disabled={saving}>{saving?'Salvando...':<><CheckCircle2 size={16}/> Salvar registro</>}</button></div></form></Modal>}
  </>
}
function headersFor(k:ResourceKey){return ({equipamentos:['EQUIPAMENTO','CÓDIGO PATRIMONIAL','FABRICANTE / MODELO','SETOR','STATUS'],tecnicos:['TÉCNICO','MATRÍCULA','ESPECIALIDADES','CONTATO','STATUS'],pecas:['PEÇA','CÓDIGO','FABRICANTE','ESTOQUE','PREÇO UNITÁRIO'],ordens:['CÓDIGO','EQUIPAMENTO','TÉCNICO','TIPO','PRIORIDADE','ABERTURA','STATUS']} as any)[k]}
function renderCells(k:ResourceKey,x:Entity){
 if(k==='equipamentos')return <><td><div className="primary-cell"><div className="table-avatar equipment"><Cpu size={16}/></div><b>{x.name||'—'}</b></div></td><td><span className="code-cell">{x.assetCode||'—'}</span></td><td>{[x.manufacturer,x.model].filter(Boolean).join(' · ')||'—'}</td><td>{nestedName(x.sector)}</td><td><Badge>{x.status||'—'}</Badge></td></>
 if(k==='tecnicos')return <><td><div className="primary-cell"><div className="table-avatar person">{(x.name||'T').slice(0,1).toUpperCase()}</div><b>{x.name||'—'}</b></div></td><td><span className="code-cell">{x.registration||'—'}</span></td><td>{Array.isArray(x.specialties)?x.specialties.join(', '):'—'}</td><td>{x.email||x.phone||'—'}</td><td><Badge>{x.status||'—'}</Badge></td></>
 if(k==='pecas')return <><td><div className="primary-cell"><div className="table-avatar parts"><Package size={16}/></div><b>{x.name||'—'}</b></div></td><td><span className="code-cell">{x.code||'—'}</span></td><td>{x.manufacturer||'—'}</td><td><div className="stock-cell"><b>{x.stockQuantity??0}</b><span className={Number(x.stockQuantity||0)<=Number(x.minimumStock||0)?'stock-low':''}>mín. {x.minimumStock??0}</span></div></td><td>{money(x.unitPrice)}</td></>
 return <><td><b className="code-cell">{x.code||'—'}</b></td><td>{nestedName(x.equipment,['name','assetCode'])}</td><td>{nestedName(x.technician)}</td><td>{x.type||'—'}</td><td><Badge>{x.priority||'—'}</Badge></td><td>{date(x.openedAt)}</td><td><Badge>{x.status||'—'}</Badge></td></>
}
function defaultForm(k:ResourceKey):Entity{
 if(k==='equipamentos')return {name:'',assetCode:'',model:'',manufacturer:'',serialNumber:'',installationDate:'',status:'ATIVO',notes:''}
 if(k==='tecnicos')return {name:'',registration:'',phone:'',email:'',specialtiesText:'',status:'ATIVO'}
 if(k==='pecas')return {name:'',code:'',manufacturer:'',unit:'UN',unitPrice:'0',stockQuantity:'0',minimumStock:'0'}
 return {code:'',equipmentId:'',technicianId:'',type:'CORRETIVA',priority:'MEDIA',status:'ABERTA',openedAt:new Date().toISOString().slice(0,16),scheduledAt:'',failureCategory:'',failureDescription:'',failureSymptom:'',failureSeverity:'MEDIA',activityDescription:'',activityHours:'0'}
}
function toForm(k:ResourceKey,x:Entity):Entity{
 const f={...defaultForm(k),...x}
 if(k==='tecnicos')f.specialtiesText=Array.isArray(x.specialties)?x.specialties.join(', '):''
 if(k==='equipamentos')f.sectorId=x.sector?.id||''
 if(k==='pecas')f.supplierId=x.supplier?.id||''
 if(k==='ordens'){f.equipmentId=x.equipment?.id||'';f.technicianId=x.technician?.id||'';f.failureCategory=x.failure?.category||'';f.failureDescription=x.failure?.description||'';f.failureSymptom=x.failure?.symptom||'';f.failureSeverity=x.failure?.severity||'MEDIA';f.activityDescription=x.activities?.[0]?.description||'';f.activityHours=x.activities?.[0]?.hours||0}
 return f
}
function buildPayload(k:ResourceKey,f:Entity):Entity{
 if(k==='equipamentos'){const p:any={name:f.name,assetCode:f.assetCode,model:f.model,manufacturer:f.manufacturer,serialNumber:f.serialNumber,installationDate:f.installationDate||null,status:f.status,notes:f.notes};if(f.sectorId)p.sector={id:f.sectorId};return p}
 if(k==='tecnicos')return {name:f.name,registration:f.registration,phone:f.phone,email:f.email,specialties:String(f.specialtiesText||'').split(',').map(s=>s.trim()).filter(Boolean),status:f.status}
 if(k==='pecas'){const p:any={name:f.name,code:f.code,manufacturer:f.manufacturer,unit:f.unit,unitPrice:Number(f.unitPrice||0),stockQuantity:Number(f.stockQuantity||0),minimumStock:Number(f.minimumStock||0)};if(f.supplierId)p.supplier={id:f.supplierId};return p}
 const p:any={code:f.code,type:f.type,priority:f.priority,status:f.status,openedAt:f.openedAt||null,scheduledAt:f.scheduledAt||null}
 if(f.equipmentId)p.equipment={id:f.equipmentId};if(f.technicianId)p.technician={id:f.technicianId}
 if(f.failureDescription||f.failureCategory||f.failureSymptom)p.failure={category:f.failureCategory,description:f.failureDescription,symptom:f.failureSymptom,severity:f.failureSeverity,detectedAt:f.openedAt||null}
 if(f.activityDescription)p.activities=[{description:f.activityDescription,completed:false,hours:Number(f.activityHours||0)}]
 return p
}
function FormFields({config,form,setForm,equip,tech}:any){
 const set=(name:string,value:any)=>setForm((f:Entity)=>({...f,[name]:value}))
 const input=(name:string,label:string,type='text',required=false,placeholder='')=><label className="form-field"><span>{label}{required&&<i>*</i>}</span><input type={type} value={form[name]??''} required={required} placeholder={placeholder} onChange={e=>set(name,e.target.value)}/></label>
 const select=(name:string,label:string,options:string[],required=true)=><label className="form-field"><span>{label}{required&&<i>*</i>}</span><select value={form[name]??''} required={required} onChange={e=>set(name,e.target.value)}>{!required&&<option value="">Selecione...</option>}{options.map(o=><option key={o} value={o}>{o}</option>)}</select></label>
 const relation=(name:string,label:string,items:Entity[],display:(x:Entity)=>string)=><label className="form-field"><span>{label}</span><select value={form[name]||''} onChange={e=>set(name,e.target.value)}><option value="">Não vincular agora</option>{items.map(x=><option key={x.id} value={x.id}>{display(x)}</option>)}</select></label>
 if(config==='equipamentos')return <div className="form-grid">{input('name','Nome do equipamento','text',true)}{input('assetCode','Código patrimonial','text',true)}{input('manufacturer','Fabricante')}{input('model','Modelo')}{input('serialNumber','Número de série')}{input('installationDate','Data de instalação','date')}{select('status','Status',['ATIVO','INATIVO','EM_MANUTENCAO','BAIXADO'])}{input('notes','Observações') }</div>
 if(config==='tecnicos')return <div className="form-grid">{input('name','Nome completo','text',true)}{input('registration','Matrícula','text',true)}{input('phone','Telefone')}{input('email','E-mail','email')}{input('specialtiesText','Especialidades (separe por vírgula)')}{select('status','Status',['ATIVO','INATIVO','AFASTADO'])}</div>
 if(config==='pecas')return <div className="form-grid">{input('name','Nome da peça','text',true)}{input('code','Código','text',true)}{input('manufacturer','Fabricante')}{select('unit','Unidade',['UN','PC','KG','L','M','CX'])}{input('unitPrice','Preço unitário','number')}{input('stockQuantity','Quantidade em estoque','number',true)}{input('minimumStock','Estoque mínimo','number') }</div>
 return <div className="form-grid">{input('code','Código da OS','text',true)}{relation('equipmentId','Equipamento',equip,x=>`${x.assetCode||''} — ${x.name||''}`)}{relation('technicianId','Técnico responsável',tech,x=>`${x.registration||''} — ${x.name||''}`)}{select('type','Tipo',['CORRETIVA','PREVENTIVA','PREDITIVA'])}{select('priority','Prioridade',['BAIXA','MEDIA','ALTA','CRITICA'])}{select('status','Status',['ABERTA','EM_ANDAMENTO','AGUARDANDO_PECA','CONCLUIDA','CANCELADA'])}{input('openedAt','Data de abertura','datetime-local')}{input('scheduledAt','Agendamento','datetime-local')}<div className="form-section-title">Registro da falha</div>{input('failureCategory','Categoria')}{input('failureSeverity','Severidade')}{labelTextarea('failureDescription','Descrição da falha',form,set)}{labelTextarea('failureSymptom','Sintomas observados',form,set)}<div className="form-section-title">Atividade inicial (opcional)</div>{labelTextarea('activityDescription','Descrição da atividade',form,set)}{input('activityHours','Horas estimadas','number')}</div>
}
function labelTextarea(name:string,label:string,form:Entity,set:(n:string,v:any)=>void){return <label className="form-field full"><span>{label}</span><textarea rows={2} value={form[name]||''} onChange={e=>set(name,e.target.value)}/></label>}
function Modal({title,subtitle,onClose,children}:any){return <div className="modal-backdrop" onMouseDown={e=>{if(e.target===e.currentTarget)onClose()}}><div className="modal"><div className="modal-head"><div><h2>{title}</h2><p>{subtitle}</p></div><button className="icon-button" onClick={onClose}><X size={19}/></button></div><div className="modal-body">{children}</div></div></div>}
function EmptyState({icon:Icon,title,text,action}:any){return <div className="empty-state"><div className="empty-icon"><Icon size={22}/></div><b>{title}</b><p>{text}</p>{action}</div>}

export default App;
