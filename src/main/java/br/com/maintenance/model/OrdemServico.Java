package br.com.maintenance.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "ordem_servico")
public class OrdemServico {
    @Id private String id;
    @NotBlank(message = "O código da ordem de serviço é obrigatório.")
    @Indexed(unique = true)
    private String code;
    @Field("equipmentId")
    @DocumentReference
    private Equipamento equipment;
    @Field("technicianId")
    @DocumentReference
    private Tecnico technician;
    private String type;
    private String priority;
    private String status;
    private LocalDateTime openedAt;
    private LocalDateTime scheduledAt;
    private LocalDateTime closedAt;
    @Valid private Falha failure;
    @Valid private List<Atividade> activities;
    @Valid private List<ItemPeca> parts;

    public OrdemServico() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Equipamento getEquipment() { return equipment; }
    public void setEquipment(Equipamento equipment) { this.equipment = equipment; }
    public Tecnico getTechnician() { return technician; }
    public void setTechnician(Tecnico technician) { this.technician = technician; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getOpenedAt() { return openedAt; }
    public void setOpenedAt(LocalDateTime openedAt) { this.openedAt = openedAt; }
    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }
    public LocalDateTime getClosedAt() { return closedAt; }
    public void setClosedAt(LocalDateTime closedAt) { this.closedAt = closedAt; }
    public Falha getFailure() { return failure; }
    public void setFailure(Falha failure) { this.failure = failure; }
    public List<Atividade> getActivities() { return activities; }
    public void setActivities(List<Atividade> activities) { this.activities = activities; }
    public List<ItemPeca> getParts() { return parts; }
    public void setParts(List<ItemPeca> parts) { this.parts = parts; }
}
