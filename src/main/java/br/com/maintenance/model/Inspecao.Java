package br.com.maintenance.model;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "inspecao")
public class Inspecao {
    @Id private String id;
    @Field("equipmentId") @DocumentReference private Equipamento equipment;
    @Field("technicianId") @DocumentReference private Tecnico technician;
    @NotNull(message = "A data da inspeção é obrigatória.") private LocalDateTime inspectionDate;
    private String status;
    private List<String> findings;
    private String observations;

    public Inspecao() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Equipamento getEquipment() { return equipment; }
    public void setEquipment(Equipamento equipment) { this.equipment = equipment; }
    public Tecnico getTechnician() { return technician; }
    public void setTechnician(Tecnico technician) { this.technician = technician; }
    public LocalDateTime getInspectionDate() { return inspectionDate; }
    public void setInspectionDate(LocalDateTime inspectionDate) { this.inspectionDate = inspectionDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public List<String> getFindings() { return findings; }
    public void setFindings(List<String> findings) { this.findings = findings; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
}
