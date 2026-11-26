package br.com.maintenance.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;

@Document(collection = "peca")
public class Peca {
    @Id private String id;
    @NotBlank(message = "O nome da peça é obrigatório.") private String name;
    @NotBlank(message = "O código da peça é obrigatório.")
    @Indexed(unique = true)
    private String code;
    private String manufacturer;
    private String unit;
    @PositiveOrZero(message = "O preço unitário não pode ser negativo.")
    private BigDecimal unitPrice;
    @NotNull(message = "A quantidade em estoque é obrigatória.")
    @PositiveOrZero(message = "A quantidade em estoque não pode ser negativa.")
    private Integer stockQuantity;
    @PositiveOrZero(message = "O estoque mínimo não pode ser negativo.")
    private Integer minimumStock;
    @Field("supplierId")
    @DocumentReference
    private Fornecedor supplier;

    public Peca() {}
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public Integer getMinimumStock() { return minimumStock; }
    public void setMinimumStock(Integer minimumStock) { this.minimumStock = minimumStock; }
    public Fornecedor getSupplier() { return supplier; }
    public void setSupplier(Fornecedor supplier) { this.supplier = supplier; }
}
