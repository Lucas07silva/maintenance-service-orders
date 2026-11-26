package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Tecnico;
import br.com.maintenance.repository.TecnicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TecnicoService {
    private final TecnicoRepository repository;

    public TecnicoService(TecnicoRepository repository) {
        this.repository = repository;
    }

    public Tecnico criar(Tecnico tecnico) {
        validarObrigatorios(tecnico);
        if (repository.existsByRegistration(tecnico.getRegistration())) {
            throw new ConflictException("Matrícula já cadastrada.");
        }
        if (tecnico.getEmail() != null && !tecnico.getEmail().isBlank() && repository.existsByEmail(tecnico.getEmail())) {
            throw new ConflictException("E-mail já cadastrado.");
        }
        tecnico.setId(null);
        return repository.save(tecnico);
    }

    public List<Tecnico> listar() { return repository.findAll(); }

    public Tecnico buscar(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Técnico não encontrado: " + id));
    }

    public Tecnico buscarPorMatricula(String matricula) {
        return repository.findByRegistration(matricula)
                .orElseThrow(() -> new NotFoundException("Técnico não encontrado com matrícula: " + matricula));
    }

    public Tecnico atualizar(String id, Tecnico dados) {
        Tecnico atual = buscar(id);
        validarObrigatorios(dados);
        if (repository.existsByRegistrationAndIdNot(dados.getRegistration(), id)) {
            throw new ConflictException("Matrícula já utilizada por outro técnico.");
        }
        if (dados.getEmail() != null && !dados.getEmail().isBlank()
                && repository.existsByEmailAndIdNot(dados.getEmail(), id)) {
            throw new ConflictException("E-mail já utilizado por outro técnico.");
        }
        dados.setId(atual.getId());
        return repository.save(dados);
    }

    public void excluir(String id) {
        if (!repository.existsById(id)) {
            throw new NotFoundException("Técnico não encontrado: " + id);
        }
        repository.deleteById(id);
    }

    private void validarObrigatorios(Tecnico tecnico) {
        if (tecnico == null || tecnico.getName() == null || tecnico.getName().isBlank()) {
            throw new IllegalArgumentException("O nome do técnico é obrigatório.");
        }
        if (tecnico.getRegistration() == null || tecnico.getRegistration().isBlank()) {
            throw new IllegalArgumentException("A matrícula do técnico é obrigatória.");
        }
    }
}
