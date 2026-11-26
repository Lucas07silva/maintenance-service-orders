package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Equipamento;
import br.com.maintenance.model.Setor;
import br.com.maintenance.repository.EquipamentoRepository;
import br.com.maintenance.repository.SetorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipamentoService {
    private final EquipamentoRepository equipamentoRepository;
    private final SetorRepository setorRepository;

    public EquipamentoService(EquipamentoRepository equipamentoRepository, SetorRepository setorRepository) {
        this.equipamentoRepository = equipamentoRepository;
        this.setorRepository = setorRepository;
    }

    public Equipamento criar(Equipamento equipamento) {
        validarDados(equipamento);
        if (equipamentoRepository.existsByAssetCode(equipamento.getAssetCode())) {
            throw new ConflictException("Código patrimonial já cadastrado.");
        }
        validarSetor(equipamento.getSector());
        equipamento.setId(null);
        return equipamentoRepository.save(equipamento);
    }

    public List<Equipamento> listar() {
        return equipamentoRepository.findAll();
    }

    public Equipamento buscar(String id) {
        return equipamentoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Equipamento não encontrado: " + id));
    }

    public Equipamento buscarPorCodigo(String codigo) {
        return equipamentoRepository.findByAssetCode(codigo)
                .orElseThrow(() -> new NotFoundException("Equipamento não encontrado com código patrimonial: " + codigo));
    }

    public Equipamento atualizar(String id, Equipamento dados) {
        Equipamento atual = buscar(id);
        validarDados(dados);
        if (equipamentoRepository.existsByAssetCodeAndIdNot(dados.getAssetCode(), id)) {
            throw new ConflictException("Código patrimonial já utilizado por outro equipamento.");
        }
        validarSetor(dados.getSector());
        dados.setId(atual.getId());
        return equipamentoRepository.save(dados);
    }

    public void excluir(String id) {
        if (!equipamentoRepository.existsById(id)) {
            throw new NotFoundException("Equipamento não encontrado: " + id);
        }
        equipamentoRepository.deleteById(id);
    }

    private void validarDados(Equipamento equipamento) {
        if (equipamento == null || equipamento.getName() == null || equipamento.getName().isBlank()) {
            throw new IllegalArgumentException("O nome do equipamento é obrigatório.");
        }
        if (equipamento.getAssetCode() == null || equipamento.getAssetCode().isBlank()) {
            throw new IllegalArgumentException("O código patrimonial é obrigatório.");
        }
    }

    private void validarSetor(Setor setor) {
        if (setor != null && (setor.getId() == null || setor.getId().isBlank() || !setorRepository.existsById(setor.getId()))) {
            throw new NotFoundException("Setor informado não foi encontrado.");
        }
    }
}
