package br.com.maintenance.service;

import br.com.maintenance.exception.ConflictException;
import br.com.maintenance.exception.NotFoundException;
import br.com.maintenance.model.Tecnico;
import br.com.maintenance.repository.TecnicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TecnicoServiceTest {
    private TecnicoRepository repository;
    private TecnicoService service;

    @BeforeEach
    void setUp() { repository = mock(TecnicoRepository.class); service = new TecnicoService(repository); }

    @Test
    void deveCriarTecnicoComMatriculaUnica() {
        Tecnico tecnico = tecnico("MAT-001");
        when(repository.existsByRegistration("MAT-001")).thenReturn(false);
        when(repository.save(tecnico)).thenReturn(tecnico);
        assertSame(tecnico, service.criar(tecnico));
        verify(repository).save(tecnico);
    }

    @Test
    void deveImpedirMatriculaDuplicada() {
        Tecnico tecnico = tecnico("MAT-001");
        when(repository.existsByRegistration("MAT-001")).thenReturn(true);
        assertThrows(ConflictException.class, () -> service.criar(tecnico));
        verify(repository, never()).save(any());
    }

    @Test
    void deveImpedirEmailDuplicado() {
        Tecnico tecnico = tecnico("MAT-002"); tecnico.setEmail("tec@empresa.com");
        when(repository.existsByRegistration("MAT-002")).thenReturn(false);
        when(repository.existsByEmail("tec@empresa.com")).thenReturn(true);
        assertThrows(ConflictException.class, () -> service.criar(tecnico));
        verify(repository, never()).save(any());
    }


    @Test
    void deveBuscarTecnicoPorMatricula() {
        Tecnico esperado = tecnico("TEC-001");
        when(repository.findByRegistration("TEC-001")).thenReturn(Optional.of(esperado));

        assertSame(esperado, service.buscarPorMatricula("TEC-001"));
    }

    @Test
    void deveLancarErroAoBuscarMatriculaInexistente() {
        when(repository.findByRegistration("TEC-404")).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> service.buscarPorMatricula("TEC-404"));
    }

    private Tecnico tecnico(String matricula) {
        Tecnico t = new Tecnico(); t.setName("Técnico de teste"); t.setRegistration(matricula); return t;
    }
}
