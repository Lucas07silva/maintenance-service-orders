package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Fornecedor;
import br.com.maintenance.model.Peca;
import br.com.maintenance.repository.FornecedorRepository;
import br.com.maintenance.repository.PecaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PecaServiceTest {
    private PecaRepository pecaRepository;
    private FornecedorRepository fornecedorRepository;
    private PecaService service;

    @BeforeEach
    void setUp() {
        pecaRepository = mock(PecaRepository.class);
        fornecedorRepository = mock(FornecedorRepository.class);
        service = new PecaService(pecaRepository, fornecedorRepository);
    }

    @Test
    void deveCadastrarPecaValidaSemFornecedor() {
        Peca peca = peca("PEC-001");
        when(pecaRepository.existsByCode("PEC-001")).thenReturn(false);
        when(pecaRepository.save(peca)).thenReturn(peca);

        assertSame(peca, service.criar(peca));
        verify(pecaRepository).save(peca);
    }

    @Test
    void deveImpedirCodigoDuplicado() {
        Peca peca = peca("PEC-001");
        when(pecaRepository.existsByCode("PEC-001")).thenReturn(true);

        assertThrows(ConflictException.class, () -> service.criar(peca));
        verify(pecaRepository, never()).save(any());
    }

    @Test
    void deveImpedirQuantidadeEmEstoqueNegativa() {
        Peca peca = peca("PEC-002");
        peca.setStockQuantity(-1);

        assertThrows(IllegalArgumentException.class, () -> service.criar(peca));
        verify(pecaRepository, never()).save(any());
    }

    @Test
    void deveImpedirFornecedorInexistente() {
        Peca peca = peca("PEC-003");
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setId("fornecedor-inexistente");
        peca.setSupplier(fornecedor);
        when(pecaRepository.existsByCode("PEC-003")).thenReturn(false);
        when(fornecedorRepository.existsById("fornecedor-inexistente")).thenReturn(false);

        assertThrows(NotFoundException.class, () -> service.criar(peca));
        verify(pecaRepository, never()).save(any());
    }

    @Test
    void deveBuscarPecaPorId() {
        Peca peca = peca("PEC-004");
        when(pecaRepository.findById("id-4")).thenReturn(Optional.of(peca));

        assertSame(peca, service.buscar("id-4"));
    }

    @Test
    void deveLancarErroAoBuscarPecaInexistente() {
        when(pecaRepository.findById("nao-existe")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.buscar("nao-existe"));
    }


    @Test
    void deveBuscarPecaPorCodigo() {
        Peca esperada = peca("PEC-006");
        when(pecaRepository.findByCode("PEC-006")).thenReturn(Optional.of(esperada));

        assertSame(esperada, service.buscarPorCodigo("PEC-006"));
    }

    @Test
    void deveLancarErroAoBuscarPecaPorCodigoInexistente() {
        when(pecaRepository.findByCode("PEC-404")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.buscarPorCodigo("PEC-404"));
    }

    @Test
    void devePreservarIdAoAtualizar() {
        Peca atual = peca("PEC-005");
        atual.setId("id-5");
        Peca alterada = peca("PEC-005");
        alterada.setName("Rolamento atualizado");
        when(pecaRepository.findById("id-5")).thenReturn(Optional.of(atual));
        when(pecaRepository.existsByCodeAndIdNot("PEC-005", "id-5")).thenReturn(false);
        when(pecaRepository.save(alterada)).thenReturn(alterada);

        Peca resposta = service.atualizar("id-5", alterada);

        assertEquals("id-5", resposta.getId());
        verify(pecaRepository).save(alterada);
    }

    @Test
    void deveExcluirPecaExistente() {
        when(pecaRepository.existsById("id-6")).thenReturn(true);

        service.excluir("id-6");

        verify(pecaRepository).deleteById("id-6");
    }

    @Test
    void deveImpedirExclusaoDePecaInexistente() {
        when(pecaRepository.existsById("nao-existe")).thenReturn(false);

        assertThrows(NotFoundException.class, () -> service.excluir("nao-existe"));
        verify(pecaRepository, never()).deleteById(anyString());
    }

    private Peca peca(String codigo) {
        Peca peca = new Peca();
        peca.setName("Rolamento industrial");
        peca.setCode(codigo);
        peca.setManufacturer("Fabricante de teste");
        peca.setUnit("UN");
        peca.setUnitPrice(new BigDecimal("25.50"));
        peca.setStockQuantity(10);
        peca.setMinimumStock(2);
        return peca;
    }
}
