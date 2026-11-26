package br.com.maintenance.controller;

import br.com.maintenance.model.Peca;
import br.com.maintenance.service.PecaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pecas")
public class PecaController {
    private final PecaService service;

    public PecaController(PecaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Peca> criar(@Valid @RequestBody Peca body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(body));
    }

    @GetMapping
    public List<Peca> listar() {
        return service.listar();
    }

    @GetMapping("/codigo/{codigo}")
    public Peca buscarPorCodigo(@PathVariable String codigo) {
        return service.buscarPorCodigo(codigo);
    }

    @GetMapping("/{id}")
    public Peca buscar(@PathVariable String id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Peca atualizar(@PathVariable String id, @Valid @RequestBody Peca body) {
        return service.atualizar(id, body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable String id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
