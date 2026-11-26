package br.com.maintenance.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;

@Document(collection = "equipamento")
public class Equipamento {
    @Id private String id;
    @NotBlank(message = "O nome do equipamento é obrigatório.") private String name;
    @NotBlank(message = "O código patrimonial é obrigatório.")
    @Indexed(unique = true)
    private String assetCode;
    private String model;
    private String manufacturer;
    private String serialNumber;
    @PastOrPresent(message = "A data de instalação não pode estar no futuro.")
    private LocalDate installationDate;
    private String status;
    @Field("sectorId")
    @DocumentReference
    private Setor sector;
    private String notes;

    public Equipamento() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAssetCode() { return assetCode; }
    public void setAssetCode(String assetCode) { this.assetCode = assetCode; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
    public LocalDate getInstallationDate() { return installationDate; }
    public void setInstallationDate(LocalDate installationDate) { this.installationDate = installationDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Setor getSector() { return sector; }
    public void setSector(Setor sector) { this.sector = sector; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
