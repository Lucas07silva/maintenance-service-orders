package br.com.maintenance.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "fornecedor")
public class Fornecedor {
    @Id private String id;
    @NotBlank(message = "O nome do fornecedor é obrigatório.") private String name;
    private String cnpj;
    private String phone;
    @Email(message = "O e-mail do fornecedor é inválido.") private String email;
    @Valid private Endereco address;

    public Fornecedor() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Endereco getAddress() { return address; }
    public void setAddress(Endereco address) { this.address = address; }
}
