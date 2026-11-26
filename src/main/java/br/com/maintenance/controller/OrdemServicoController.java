package br.com.maintenance.controller;

import br.com.maintenance.model.OrdemServico;
import br.com.maintenance.service.OrdemServicoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ordens-servico")
public class OrdemServicoController {
    private final OrdemServicoService service;
    public OrdemServicoController(OrdemServicoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<OrdemServico> criar(@Valid @RequestBody OrdemServico body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(body));
    }
    @GetMapping
    public List<OrdemServico> listar() { return service.listar(); }
    @GetMapping("/codigo/{codigo}")
    public OrdemServico buscarPorCodigo(@PathVariable String codigo) {
        return service.buscarPorCodigo(codigo);
    }

    @GetMapping("/{id}")
    public OrdemServico buscar(@PathVariable String id) { return service.buscar(id); }
    @PutMapping("/{id}")
    public OrdemServico atualizar(@PathVariable String id, @Valid @RequestBody OrdemServico body) {
        return service.atualizar(id, body);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
