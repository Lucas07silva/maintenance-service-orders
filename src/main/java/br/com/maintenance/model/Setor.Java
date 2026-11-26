package br.com.maintenance.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "setor")
public class Setor {
    @Id private String id;
    @NotBlank(message = "O nome do setor é obrigatório.") private String name;
    private String description;
    @Valid private LocalizacaoSetor location;
    @Field("companyId")
    @DocumentReference
    private Empresa company;

    public Setor() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalizacaoSetor getLocation() { return location; }
    public void setLocation(LocalizacaoSetor location) { this.location = location; }
    public Empresa getCompany() { return company; }
    public void setCompany(Empresa company) { this.company = company; }
}
