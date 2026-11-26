package br.com.maintenance.repository;

import br.com.maintenance.model.Tecnico;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface TecnicoRepository extends MongoRepository<Tecnico, String> {
    Optional<Tecnico> findByRegistration(String registration);
    boolean existsByRegistration(String registration);
    boolean existsByRegistrationAndIdNot(String registration, String id);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, String id);
}
