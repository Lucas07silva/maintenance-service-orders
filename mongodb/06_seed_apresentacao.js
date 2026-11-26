// Dados de demonstração para a apresentação acadêmica.
// Banco correto da aplicação: maintenance_service_orders
// Execução: mongosh "mongodb://localhost:27017/maintenance_service_orders" --file mongodb/06_seed_apresentacao.js
//
// SEGURANÇA: este script NÃO executa deleteMany() e NÃO apaga coleções.
// Ele faz upsert (substitui/cria) somente documentos com os _id fixos abaixo.
// Os códigos usam o prefixo AULA-2026 para reduzir colisões com seus dados de teste.
// Execute em banco local/de desenvolvimento, nunca em produção.

const database = db.getSiblingDB("maintenance_service_orders");

const ids = {
  company: ObjectId("66a000000000000000000001"),
  sectorProd: ObjectId("66a000000000000000000002"),
  sectorMaint: ObjectId("66a000000000000000000003"),
  equipment: ObjectId("66a000000000000000000004"),
  equipment2: ObjectId("66a000000000000000000005"),
  equipment3: ObjectId("66a000000000000000000006"),
  technician: ObjectId("66a000000000000000000007"),
  technician2: ObjectId("66a000000000000000000008"),
  technician3: ObjectId("66a000000000000000000009"),
  supplier: ObjectId("66a00000000000000000000a"),
  supplier2: ObjectId("66a00000000000000000000b"),
  part: ObjectId("66a00000000000000000000c"),
  part2: ObjectId("66a00000000000000000000d"),
  part3: ObjectId("66a00000000000000000000e"),
  partLowStock: ObjectId("66a00000000000000000000f"),
  order: ObjectId("66a000000000000000000010"),
  order2: ObjectId("66a000000000000000000011"),
  order3: ObjectId("66a000000000000000000012"),
  inspection: ObjectId("66a000000000000000000013"),
  inspection2: ObjectId("66a000000000000000000014"),
  plan: ObjectId("66a000000000000000000015"),
  plan2: ObjectId("66a000000000000000000016"),
  history: ObjectId("66a000000000000000000017"),
  history2: ObjectId("66a000000000000000000018"),
  deleteEquipment: ObjectId("66a000000000000000000019"),
  deleteTechnician: ObjectId("66a00000000000000000001a"),
  deletePart: ObjectId("66a00000000000000000001b"),
  deleteOrder: ObjectId("66a00000000000000000001c")
};

function upsert(collectionName, document) {
  database.getCollection(collectionName).replaceOne(
    { _id: document._id },
    document,
    { upsert: true }
  );
  print("OK: " + collectionName + " / " + document._id);
}

// 1) Empresa e setores (Setor referencia Empresa por companyId).
upsert("empresa", {
  _id: ids.company,
  name: "Indústria Modelo de Demonstração Ltda.",
  cnpj: "00.000.000/0001-00",
  phone: "75900000001",
  email: "contato@empresa-exemplo.com",
  address: {
    street: "Avenida Industrial",
    number: "100",
    neighborhood: "Centro Industrial",
    city: "Feira de Santana",
    state: "BA",
    postalCode: "44000-000"
  }
});

upsert("setor", {
  _id: ids.sectorProd,
  name: "Produção",
  description: "Área de operação e produção industrial.",
  location: { building: "Bloco A", floor: 1, area: "Linha de produção" },
  companyId: ids.company
});
upsert("setor", {
  _id: ids.sectorMaint,
  name: "Manutenção",
  description: "Área de apoio e manutenção dos equipamentos.",
  location: { building: "Bloco B", floor: 0, area: "Oficina" },
  companyId: ids.company
});

// 2) Fornecedores.
upsert("fornecedor", {
  _id: ids.supplier,
  name: "Suprimentos Industriais Bahia (Demo)",
  cnpj: "11.111.111/0001-11",
  phone: "75900000002",
  email: "vendas@fornecedor-exemplo.com",
  address: {
    street: "Rua do Comércio",
    number: "250",
    neighborhood: "Centro",
    city: "Feira de Santana",
    state: "BA",
    postalCode: "44001-000"
  }
});
upsert("fornecedor", {
  _id: ids.supplier2,
  name: "Componentes Técnicos (Demo)",
  cnpj: "22.222.222/0001-22",
  phone: "75900000003",
  email: "atendimento@componentes-exemplo.com",
  address: {
    street: "Avenida das Peças",
    number: "500",
    neighborhood: "Tomba",
    city: "Feira de Santana",
    state: "BA",
    postalCode: "44090-000"
  }
});

// 3) Técnicos.
upsert("tecnico", {
  _id: ids.technician,
  name: "Carlos Souza (Demonstração)",
  registration: "AULA-2026-TEC-001",
  phone: "75900000101",
  email: "carlos.souza@example.com",
  specialties: ["Mecânica industrial", "Hidráulica"],
  status: "ATIVO"
});
upsert("tecnico", {
  _id: ids.technician2,
  name: "Mariana Lima (Demonstração)",
  registration: "AULA-2026-TEC-002",
  phone: "75900000102",
  email: "mariana.lima@example.com",
  specialties: ["Elétrica industrial", "Automação"],
  status: "ATIVO"
});
upsert("tecnico", {
  _id: ids.technician3,
  name: "Rafael Santos (Demonstração)",
  registration: "AULA-2026-TEC-003",
  phone: "75900000103",
  email: "rafael.santos@example.com",
  specialties: ["Instrumentação", "Manutenção preventiva"],
  status: "ATIVO"
});

// 4) Equipamentos (sectorId referencia Setor).
upsert("equipamento", {
  _id: ids.equipment,
  name: "Motor Elétrico W22 (Demonstração)",
  assetCode: "AULA-2026-EQP-001",
  model: "W22 10CV",
  manufacturer: "WEG",
  serialNumber: "AULA-SN-EQP-001",
  installationDate: ISODate("2023-04-15T12:00:00Z"),
  status: "ATIVO",
  sectorId: ids.sectorProd,
  notes: "Equipamento principal da demonstração."
});
upsert("equipamento", {
  _id: ids.equipment2,
  name: "Compressor de Ar (Demonstração)",
  assetCode: "AULA-2026-EQP-002",
  model: "CPS 20",
  manufacturer: "Schulz",
  serialNumber: "AULA-SN-EQP-002",
  installationDate: ISODate("2022-08-20T12:00:00Z"),
  status: "ATIVO",
  sectorId: ids.sectorMaint,
  notes: "Compressor utilizado nos exemplos de manutenção."
});
upsert("equipamento", {
  _id: ids.equipment3,
  name: "Bomba Centrífuga (Demonstração)",
  assetCode: "AULA-2026-EQP-003",
  model: "BC-500",
  manufacturer: "KSB",
  serialNumber: "AULA-SN-EQP-003",
  installationDate: ISODate("2021-11-05T12:00:00Z"),
  status: "EM_MANUTENCAO",
  sectorId: ids.sectorProd,
  notes: "Bomba centrífuga usada em exemplos de OS corretiva."
});

// 5) Peças (supplierId referencia Fornecedor).
upsert("peca", {
  _id: ids.part,
  name: "Rolamento industrial 6205",
  code: "AULA-2026-PEC-001",
  manufacturer: "SKF (Demo)",
  unit: "UN",
  unitPrice: Decimal128("89.90"),
  stockQuantity: Int32(24),
  minimumStock: Int32(5),
  supplierId: ids.supplier
});
upsert("peca", {
  _id: ids.part2,
  name: "Selo mecânico",
  code: "AULA-2026-PEC-002",
  manufacturer: "John Crane (Demo)",
  unit: "UN",
  unitPrice: Decimal128("145.50"),
  stockQuantity: Int32(12),
  minimumStock: Int32(3),
  supplierId: ids.supplier
});
upsert("peca", {
  _id: ids.part3,
  name: "Correia industrial",
  code: "AULA-2026-PEC-003",
  manufacturer: "Continental (Demo)",
  unit: "UN",
  unitPrice: Decimal128("32.90"),
  stockQuantity: Int32(8),
  minimumStock: Int32(2),
  supplierId: ids.supplier2
});
upsert("peca", {
  _id: ids.partLowStock,
  name: "Sensor de temperatura",
  code: "AULA-2026-PEC-004",
  manufacturer: "Instrumentação Demo",
  unit: "UN",
  unitPrice: Decimal128("450.00"),
  stockQuantity: Int32(2),
  minimumStock: Int32(1),
  supplierId: ids.supplier2
});

// 6) Ordens de serviço (equipmentId, technicianId e partId são referências).
upsert("ordem_servico", {
  _id: ids.order,
  code: "AULA-2026-OS-001",
  equipmentId: ids.equipment,
  technicianId: ids.technician,
  type: "PREVENTIVA",
  priority: "ALTA",
  status: "EM_ANDAMENTO",
  openedAt: ISODate("2026-11-10T09:00:00Z"),
  scheduledAt: ISODate("2026-11-17T13:00:00Z"),
  closedAt: null,
  failure: {
    category: "MECANICA",
    description: "Vibração acima do padrão durante a operação.",
    symptom: "Ruído e vibração no conjunto rotativo.",
    severity: "MEDIA",
    detectedAt: ISODate("2026-11-10T08:30:00Z")
  },
  activities: [
    { description: "Inspecionar fixação e alinhamento do motor.", completed: true, hours: 1.5 },
    { description: "Verificar rolamentos e lubrificação.", completed: false, hours: 2.0 }
  ],
  parts: [
    { partId: ids.part, quantity: Int32(2), unitPrice: Decimal128("89.90") },
    { partId: ids.part2, quantity: Int32(1), unitPrice: Decimal128("145.50") }
  ]
});
upsert("ordem_servico", {
  _id: ids.order2,
  code: "AULA-2026-OS-002",
  equipmentId: ids.equipment2,
  technicianId: ids.technician2,
  type: "CORRETIVA",
  priority: "MEDIA",
  status: "ABERTA",
  openedAt: ISODate("2026-11-12T10:00:00Z"),
  scheduledAt: ISODate("2026-11-18T08:00:00Z"),
  closedAt: null,
  failure: {
    category: "ELETRICA",
    description: "Oscilação na pressão de saída do compressor.",
    symptom: "Queda de pressão durante uso contínuo.",
    severity: "MEDIA",
    detectedAt: ISODate("2026-11-12T09:40:00Z")
  },
  activities: [
    { description: "Verificar pressostato e conexões.", completed: false, hours: 1.0 }
  ],
  parts: [
    { partId: ids.part3, quantity: Int32(1), unitPrice: Decimal128("32.90") }
  ]
});
upsert("ordem_servico", {
  _id: ids.order3,
  code: "AULA-2026-OS-003",
  equipmentId: ids.equipment3,
  technicianId: ids.technician3,
  type: "CORRETIVA",
  priority: "BAIXA",
  status: "CONCLUIDA",
  openedAt: ISODate("2026-10-28T08:00:00Z"),
  scheduledAt: ISODate("2026-10-29T08:00:00Z"),
  closedAt: ISODate("2026-10-29T11:30:00Z"),
  failure: {
    category: "MECANICA",
    description: "Vedação com desgaste identificado.",
    symptom: "Pequeno vazamento na carcaça.",
    severity: "BAIXA",
    detectedAt: ISODate("2026-10-28T07:45:00Z")
  },
  activities: [
    { description: "Substituir vedação.", completed: true, hours: 2.0 },
    { description: "Realizar teste de funcionamento.", completed: true, hours: 1.5 }
  ],
  parts: [
    { partId: ids.partLowStock, quantity: Int32(1), unitPrice: Decimal128("450.00") }
  ]
});

// 7) Inspeções.
upsert("inspecao", {
  _id: ids.inspection,
  equipmentId: ids.equipment,
  technicianId: ids.technician,
  inspectionDate: ISODate("2026-11-09T14:00:00Z"),
  status: "APROVADA_COM_OBSERVACAO",
  findings: ["Vibração levemente acima do padrão", "Reapertar fixação na próxima parada"],
  observations: "Inspeção de demonstração vinculada ao motor principal."
});
upsert("inspecao", {
  _id: ids.inspection2,
  equipmentId: ids.equipment2,
  technicianId: ids.technician2,
  inspectionDate: ISODate("2026-11-11T15:30:00Z"),
  status: "PENDENTE",
  findings: ["Verificar pressostato"],
  observations: "Aguardar janela de parada para concluir a inspeção."
});

// 8) Planos de manutenção.
upsert("plano_manutencao", {
  _id: ids.plan,
  name: "Plano preventivo do motor",
  description: "Rotina periódica de inspeção do motor elétrico.",
  equipmentId: ids.equipment,
  frequencyDays: Int32(30),
  nextMaintenance: ISODate("2026-12-10T12:00:00Z"),
  activities: ["Verificar vibração", "Inspecionar rolamentos", "Conferir conexões elétricas"],
  status: "ATIVO"
});
upsert("plano_manutencao", {
  _id: ids.plan2,
  name: "Plano mensal do compressor",
  description: "Inspeção mensal do sistema pneumático.",
  equipmentId: ids.equipment2,
  frequencyDays: Int32(30),
  nextMaintenance: ISODate("2026-12-12T12:00:00Z"),
  activities: ["Drenar reservatório", "Verificar correias", "Conferir pressão"],
  status: "ATIVO"
});

// 9) Histórico de manutenção.
upsert("historico_manutencao", {
  _id: ids.history,
  equipmentId: ids.equipment,
  serviceOrderId: ids.order,
  maintenanceDate: ISODate("2026-11-10T11:30:00Z"),
  maintenanceType: "PREVENTIVA",
  description: "Inspeção inicial e avaliação do conjunto rotativo.",
  technicianId: ids.technician,
  observations: "Atividade parcialmente concluída; OS permanece em andamento."
});
upsert("historico_manutencao", {
  _id: ids.history2,
  equipmentId: ids.equipment3,
  serviceOrderId: ids.order3,
  maintenanceDate: ISODate("2026-10-29T11:30:00Z"),
  maintenanceType: "CORRETIVA",
  description: "Substituição da vedação e teste funcional.",
  technicianId: ids.technician3,
  observations: "Equipamento liberado após teste."
});

// 10) Registros isolados para demonstrar DELETE sem afetar os dados principais.
upsert("equipamento", {
  _id: ids.deleteEquipment,
  name: "Equipamento descartável para teste DELETE",
  assetCode: "AULA-2026-DEL-EQP",
  model: "TESTE",
  manufacturer: "Demonstração",
  serialNumber: "AULA-DEL-EQP",
  installationDate: ISODate("2024-01-01T12:00:00Z"),
  status: "INATIVO",
  sectorId: ids.sectorMaint,
  notes: "Registro isolado. Pode ser excluído no teste final."
});
upsert("tecnico", {
  _id: ids.deleteTechnician,
  name: "Técnico descartável para teste DELETE",
  registration: "AULA-2026-DEL-TEC",
  phone: "75900000991",
  email: "delete.tecnico@example.com",
  specialties: ["Teste"],
  status: "INATIVO"
});
upsert("peca", {
  _id: ids.deletePart,
  name: "Peça descartável para teste DELETE",
  code: "AULA-2026-DEL-PEC",
  manufacturer: "Demonstração",
  unit: "UN",
  unitPrice: Decimal128("1.00"),
  stockQuantity: Int32(1),
  minimumStock: Int32(0),
  supplierId: ids.supplier
});
upsert("ordem_servico", {
  _id: ids.deleteOrder,
  code: "AULA-2026-DEL-OS",
  equipmentId: ids.deleteEquipment,
  technicianId: ids.deleteTechnician,
  type: "CORRETIVA",
  priority: "BAIXA",
  status: "ABERTA",
  openedAt: ISODate("2026-11-16T09:00:00Z"),
  scheduledAt: null,
  closedAt: null,
  failure: null,
  activities: [],
  parts: [
    { partId: ids.deletePart, quantity: Int32(1), unitPrice: Decimal128("1.00") }
  ]
});

print("\nSeed de apresentação concluído no banco: " + database.getName());
print("Nenhuma coleção foi apagada. Documentos da apresentação foram inseridos/atualizados por _id.");
print("Coleções populadas: empresa, setor, equipamento, tecnico, fornecedor, peca, ordem_servico, inspecao, plano_manutencao, historico_manutencao.");
