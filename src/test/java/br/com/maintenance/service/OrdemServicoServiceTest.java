package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.*;
import br.com.maintenance.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrdemServicoServiceTest {
    private OrdemServicoRepository ordemRepository;
    private EquipamentoRepository equipamentoRepository;
    private TecnicoRepository tecnicoRepository;
    private PecaRepository pecaRepository;
    private OrdemServicoService service;

    @BeforeEach
    void setUp() {
        ordemRepository = mock(OrdemServicoRepository.class);
        equipamentoRepository = mock(EquipamentoRepository.class);
        tecnicoRepository = mock(TecnicoRepository.class);
        pecaRepository = mock(PecaRepository.class);
        service = new OrdemServicoService(ordemRepository, equipamentoRepository, tecnicoRepository, pecaRepository);
    }

    @Test
    void deveCriarOrdemComEquipamentoExistente() {
        OrdemServico ordem = ordem("OS-001", "equip-1");
        when(ordemRepository.existsByCode("OS-001")).thenReturn(false);
        when(equipamentoRepository.existsById("equip-1")).thenReturn(true);
        when(ordemRepository.save(ordem)).thenReturn(ordem);
        assertSame(ordem, service.criar(ordem));
        verify(ordemRepository).save(ordem);
    }

    @Test
    void deveRejeitarEquipamentoInexistente() {
        OrdemServico ordem = ordem("OS-001", "equip-x");
        when(ordemRepository.existsByCode("OS-001")).thenReturn(false);
        when(equipamentoRepository.existsById("equip-x")).thenReturn(false);
        assertThrows(NotFoundException.class, () -> service.criar(ordem));
        verify(ordemRepository, never()).save(any());
    }

    @Test
    void deveImpedirCodigoDeOrdemDuplicado() {
        OrdemServico ordem = ordem("OS-001", "equip-1");
        when(ordemRepository.existsByCode("OS-001")).thenReturn(true);
        assertThrows(ConflictException.class, () -> service.criar(ordem));
        verify(ordemRepository, never()).save(any());
    }

    @Test
    void deveRejeitarPecaSemCadastroOuEstoqueInsuficiente() {
        OrdemServico ordem = ordem("OS-002", "equip-1");
        ItemPeca item = new ItemPeca();
        Peca referencia = new Peca(); referencia.setId("peca-1");
        item.setPart(referencia); item.setQuantity(5);
        ordem.setParts(java.util.List.of(item));
        Peca cadastrada = new Peca(); cadastrada.setId("peca-1"); cadastrada.setCode("P-1"); cadastrada.setStockQuantity(2);
        when(ordemRepository.existsByCode("OS-002")).thenReturn(false);
        when(equipamentoRepository.existsById("equip-1")).thenReturn(true);
        when(pecaRepository.findById("peca-1")).thenReturn(Optional.of(cadastrada));
        assertThrows(ConflictException.class, () -> service.criar(ordem));
        verify(ordemRepository, never()).save(any());
    }


    @Test
    void deveBuscarOrdemDeServicoPorCodigo() {
        OrdemServico esperada = ordem("OS-006", "equip-1");
        when(ordemRepository.findByCode("OS-006")).thenReturn(Optional.of(esperada));

        assertSame(esperada, service.buscarPorCodigo("OS-006"));
    }

    @Test
    void deveLancarErroAoBuscarOrdemPorCodigoInexistente() {
        when(ordemRepository.findByCode("OS-404")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.buscarPorCodigo("OS-404"));
    }

    private OrdemServico ordem(String codigo, String equipamentoId) {
        OrdemServico o = new OrdemServico(); o.setCode(codigo);
        Equipamento equipamento = new Equipamento(); equipamento.setId(equipamentoId); o.setEquipment(equipamento);
        return o;
    }
}
