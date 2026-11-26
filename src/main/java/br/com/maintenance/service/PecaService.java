package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Fornecedor;
import br.com.maintenance.model.Peca;
import br.com.maintenance.repository.FornecedorRepository;
import br.com.maintenance.repository.PecaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PecaService {
    private final PecaRepository pecaRepository;
    private final FornecedorRepository fornecedorRepository;

    public PecaService(PecaRepository pecaRepository, FornecedorRepository fornecedorRepository) {
        this.pecaRepository = pecaRepository;
        this.fornecedorRepository = fornecedorRepository;
    }

    public Peca criar(Peca peca) {
        validarDados(peca);

        if (pecaRepository.existsByCode(peca.getCode())) {
            throw new ConflictException("Código da peça já cadastrado.");
        }

        validarFornecedor(peca.getSupplier());
        peca.setId(null);
        return pecaRepository.save(peca);
    }

    public List<Peca> listar() {
        return pecaRepository.findAll();
    }

    public Peca buscar(String id) {
        return pecaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Peça não encontrada: " + id));
    }

    public Peca buscarPorCodigo(String codigo) {
        return pecaRepository.findByCode(codigo)
                .orElseThrow(() -> new NotFoundException("Peça não encontrada com código: " + codigo));
    }

    public Peca atualizar(String id, Peca dados) {
        Peca atual = buscar(id);
        validarDados(dados);

        if (pecaRepository.existsByCodeAndIdNot(dados.getCode(), id)) {
            throw new ConflictException("Código da peça já utilizado por outro registro.");
        }

        validarFornecedor(dados.getSupplier());
        dados.setId(atual.getId());
        return pecaRepository.save(dados);
    }

    public void excluir(String id) {
        if (!pecaRepository.existsById(id)) {
            throw new NotFoundException("Peça não encontrada: " + id);
        }
        pecaRepository.deleteById(id);
    }

    private void validarDados(Peca peca) {
        if (peca == null) {
            throw new IllegalArgumentException("Os dados da peça são obrigatórios.");
        }
        if (peca.getName() == null || peca.getName().isBlank()) {
            throw new IllegalArgumentException("O nome da peça é obrigatório.");
        }
        if (peca.getCode() == null || peca.getCode().isBlank()) {
            throw new IllegalArgumentException("O código da peça é obrigatório.");
        }
        if (peca.getStockQuantity() == null) {
            throw new IllegalArgumentException("A quantidade em estoque é obrigatória.");
        }
        if (peca.getStockQuantity() < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
        }
        if (peca.getMinimumStock() != null && peca.getMinimumStock() < 0) {
            throw new IllegalArgumentException("O estoque mínimo não pode ser negativo.");
        }
        if (peca.getUnitPrice() != null && peca.getUnitPrice().signum() < 0) {
            throw new IllegalArgumentException("O preço unitário não pode ser negativo.");
        }
    }

    private void validarFornecedor(Fornecedor fornecedor) {
        if (fornecedor == null) {
            return;
        }
        if (fornecedor.getId() == null || fornecedor.getId().isBlank()
                || !fornecedorRepository.existsById(fornecedor.getId())) {
            throw new NotFoundException("Fornecedor informado na peça não foi encontrado.");
        }
    }
}
