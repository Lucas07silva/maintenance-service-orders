package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Equipamento;
import br.com.maintenance.model.Setor;
import br.com.maintenance.repository.EquipamentoRepository;
import br.com.maintenance.repository.SetorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipamentoServiceTest {
    private EquipamentoRepository repository;
    private SetorRepository setorRepository;
    private EquipamentoService service;

    @BeforeEach
    void setUp() {
        repository = mock(EquipamentoRepository.class);
        setorRepository = mock(SetorRepository.class);
        service = new EquipamentoService(repository, setorRepository);
    }

    @Test
    void deveCriarEquipamentoValido() {
        Equipamento equipamento = equipamento("EQ-001");
        when(repository.existsByAssetCode("EQ-001")).thenReturn(false);
        when(repository.save(equipamento)).thenReturn(equipamento);

        assertSame(equipamento, service.criar(equipamento));
        verify(repository).save(equipamento);
    }

    @Test
    void deveImpedirCodigoPatrimonialDuplicado() {
        Equipamento equipamento = equipamento("EQ-001");
        when(repository.existsByAssetCode("EQ-001")).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.criar(equipamento));
        verify(repository, never()).save(any());
    }

    @Test
    void deveImpedirReferenciaASetorInexistente() {
        Equipamento equipamento = equipamento("EQ-002");
        Setor setor = new Setor(); setor.setId("setor-inexistente");
        equipamento.setSector(setor);
        when(repository.existsByAssetCode("EQ-002")).thenReturn(false);
        when(setorRepository.existsById("setor-inexistente")).thenReturn(false);

        assertThrows(NotFoundException.class, () -> service.criar(equipamento));
        verify(repository, never()).save(any());
    }

    @Test
    void devePreservarIdAoAtualizar() {
        Equipamento atual = equipamento("EQ-001"); atual.setId("id-1");
        Equipamento alterado = equipamento("EQ-001");
        when(repository.findById("id-1")).thenReturn(Optional.of(atual));
        when(repository.existsByAssetCodeAndIdNot("EQ-001", "id-1")).thenReturn(false);
        when(repository.save(alterado)).thenReturn(alterado);

        Equipamento resposta = service.atualizar("id-1", alterado);
        assertEquals("id-1", resposta.getId());
        verify(repository).save(alterado);
    }


    @Test
    void deveBuscarEquipamentoPorCodigoPatrimonial() {
        Equipamento esperado = equipamento("EQ-001");
        when(repository.findByAssetCode("EQ-001")).thenReturn(Optional.of(esperado));

        assertSame(esperado, service.buscarPorCodigo("EQ-001"));
    }

    @Test
    void deveLancarErroAoBuscarEquipamentoPorCodigoInexistente() {
        when(repository.findByAssetCode("EQ-404")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.buscarPorCodigo("EQ-404"));
    }

    private Equipamento equipamento(String codigo) {
        Equipamento e = new Equipamento(); e.setName("Motor de teste"); e.setAssetCode(codigo); return e;
    }
}
