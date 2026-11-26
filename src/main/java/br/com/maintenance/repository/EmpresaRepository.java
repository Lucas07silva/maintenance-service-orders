package br.com.maintenance.repository;
import br.com.maintenance.model.Empresa;
import org.springframework.data.mongodb.repository.MongoRepository;
public interface EmpresaRepository extends MongoRepository<Empresa, String> {}
