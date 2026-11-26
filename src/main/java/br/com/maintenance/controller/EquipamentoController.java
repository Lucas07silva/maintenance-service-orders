package br.com.maintenance.controller;

import br.com.maintenance.model.Equipamento;
import br.com.maintenance.service.EquipamentoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipamentos")
public class EquipamentoController {
    private final EquipamentoService service;
    public EquipamentoController(EquipamentoService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Equipamento> criar(@Valid @RequestBody Equipamento body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(body));
    }
    @GetMapping
    public List<Equipamento> listar() { return service.listar(); }
    @GetMapping("/codigo/{codigo}")
    public Equipamento buscarPorCodigo(@PathVariable String codigo) {
        return service.buscarPorCodigo(codigo);
    }

    @GetMapping("/{id}")
    public Equipamento buscar(@PathVariable String id) { return service.buscar(id); }
    @PutMapping("/{id}")
    public Equipamento atualizar(@PathVariable String id, @Valid @RequestBody Equipamento body) {
        return service.atualizar(id, body);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
