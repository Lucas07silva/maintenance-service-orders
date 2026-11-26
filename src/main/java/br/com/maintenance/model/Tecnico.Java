package br.com.maintenance.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Document(collection = "tecnico")
public class Tecnico {
    @Id private String id;
    @NotBlank(message = "O nome do técnico é obrigatório.") private String name;
    @NotBlank(message = "A matrícula do técnico é obrigatória.")
    @Indexed(unique = true)
    private String registration;
    private String phone;
    @Email(message = "O e-mail do técnico é inválido.") private String email;
    private List<String> specialties;
    private String status;

    public Tecnico() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRegistration() { return registration; }
    public void setRegistration(String registration) { this.registration = registration; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<String> getSpecialties() { return specialties; }
    public void setSpecialties(List<String> specialties) { this.specialties = specialties; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
