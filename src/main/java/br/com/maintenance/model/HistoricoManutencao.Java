package br.com.maintenance.model;

import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Document(collection = "historico_manutencao")
public class HistoricoManutencao {
    @Id private String id;
    @Field("equipmentId") @DocumentReference private Equipamento equipment;
    @Field("serviceOrderId") @DocumentReference private OrdemServico serviceOrder;
    @NotNull(message = "A data da manutenção é obrigatória.") private LocalDateTime maintenanceDate;
    private String maintenanceType;
    private String description;
    @Field("technicianId") @DocumentReference private Tecnico technician;
    private String observations;

    public HistoricoManutencao() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Equipamento getEquipment() { return equipment; }
    public void setEquipment(Equipamento equipment) { this.equipment = equipment; }
    public OrdemServico getServiceOrder() { return serviceOrder; }
    public void setServiceOrder(OrdemServico serviceOrder) { this.serviceOrder = serviceOrder; }
    public LocalDateTime getMaintenanceDate() { return maintenanceDate; }
    public void setMaintenanceDate(LocalDateTime maintenanceDate) { this.maintenanceDate = maintenanceDate; }
    public String getMaintenanceType() { return maintenanceType; }
    public void setMaintenanceType(String maintenanceType) { this.maintenanceType = maintenanceType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Tecnico getTechnician() { return technician; }
    public void setTechnician(Tecnico technician) { this.technician = technician; }
    public String getObservations() { return observations; }
    public void setObservations(String observations) { this.observations = observations; }
}
