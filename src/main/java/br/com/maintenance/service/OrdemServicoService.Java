package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Equipamento;
import br.com.maintenance.model.ItemPeca;
import br.com.maintenance.model.OrdemServico;
import br.com.maintenance.model.Peca;
import br.com.maintenance.model.Tecnico;
import br.com.maintenance.repository.EquipamentoRepository;
import br.com.maintenance.repository.OrdemServicoRepository;
import br.com.maintenance.repository.PecaRepository;
import br.com.maintenance.repository.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrdemServicoService {
    private final OrdemServicoRepository ordemRepository;
    private final EquipamentoRepository equipamentoRepository;
    private final TecnicoRepository tecnicoRepository;
    private final PecaRepository pecaRepository;

    public OrdemServicoService(OrdemServicoRepository ordemRepository,
                               EquipamentoRepository equipamentoRepository,
                               TecnicoRepository tecnicoRepository,
                               PecaRepository pecaRepository) {
        this.ordemRepository = ordemRepository;
        this.equipamentoRepository = equipamentoRepository;
        this.tecnicoRepository = tecnicoRepository;
        this.pecaRepository = pecaRepository;
    }

    public OrdemServico criar(OrdemServico ordem) {
        validarObrigatorios(ordem);
        if (ordemRepository.existsByCode(ordem.getCode())) {
            throw new ConflictException("Código da ordem de serviço já cadastrado.");
        }
        validarReferencias(ordem);
        ordem.setId(null);
        return ordemRepository.save(ordem);
    }

    public List<OrdemServico> listar() { return ordemRepository.findAll(); }

    public OrdemServico buscar(String id) {
        return ordemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Ordem de serviço não encontrada: " + id));
    }

    public OrdemServico buscarPorCodigo(String codigo) {
        return ordemRepository.findByCode(codigo)
                .orElseThrow(() -> new NotFoundException("Ordem de serviço não encontrada com código: " + codigo));
    }

    public OrdemServico atualizar(String id, OrdemServico dados) {
        OrdemServico atual = buscar(id);
        validarObrigatorios(dados);
        if (ordemRepository.existsByCodeAndIdNot(dados.getCode(), id)) {
            throw new ConflictException("Código da ordem já utilizado por outro registro.");
        }
        validarReferencias(dados);
        dados.setId(atual.getId());
        return ordemRepository.save(dados);
    }

    public void excluir(String id) {
        if (!ordemRepository.existsById(id)) {
            throw new NotFoundException("Ordem de serviço não encontrada: " + id);
        }
        ordemRepository.deleteById(id);
    }

    private void validarObrigatorios(OrdemServico ordem) {
        if (ordem == null || ordem.getCode() == null || ordem.getCode().isBlank()) {
            throw new IllegalArgumentException("O código da ordem de serviço é obrigatório.");
        }
        if (ordem.getEquipment() == null || ordem.getEquipment().getId() == null
                || ordem.getEquipment().getId().isBlank()) {
            throw new IllegalArgumentException("A ordem de serviço precisa informar o equipamento.");
        }
    }

    private void validarReferencias(OrdemServico ordem) {
        Equipamento equipamento = ordem.getEquipment();
        if (!equipamentoRepository.existsById(equipamento.getId())) {
            throw new NotFoundException("Equipamento informado na ordem não foi encontrado.");
        }

        Tecnico tecnico = ordem.getTechnician();
        if (tecnico != null && (tecnico.getId() == null || tecnico.getId().isBlank() || !tecnicoRepository.existsById(tecnico.getId()))) {
            throw new NotFoundException("Técnico informado na ordem não foi encontrado.");
        }

        if (ordem.getParts() == null) return;
        for (ItemPeca item : ordem.getParts()) {
            if (item == null || item.getPart() == null || item.getPart().getId() == null || item.getPart().getId().isBlank()) {
                throw new IllegalArgumentException("Cada item de peça precisa informar a peça cadastrada.");
            }
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new IllegalArgumentException("A quantidade de cada peça deve ser maior que zero.");
            }
            Peca peca = pecaRepository.findById(item.getPart().getId())
                    .orElseThrow(() -> new NotFoundException("Peça informada na ordem não foi encontrada."));
            // A quantidade em estoque é verificada, mas não debitada automaticamente.
            if (peca.getStockQuantity() != null && item.getQuantity() > peca.getStockQuantity()) {
                throw new ConflictException("Quantidade solicitada maior que o estoque disponível para a peça " + peca.getCode() + ".");
            }
        }
    }
}
