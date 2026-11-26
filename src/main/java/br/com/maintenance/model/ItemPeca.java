package br.com.maintenance.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import java.math.BigDecimal;

/** Item incorporado à ordem; a peça cadastrada permanece em sua própria coleção. */
public class ItemPeca {
    @NotNull(message = "A peça do item é obrigatória.")
    @Field("partId")
    @DocumentReference
    private Peca part;

    @NotNull(message = "A quantidade da peça é obrigatória.")
    @Positive(message = "A quantidade da peça deve ser maior que zero.")
    private Integer quantity;

    @PositiveOrZero(message = "O preço unitário não pode ser negativo.")
    private BigDecimal unitPrice;

    public ItemPeca() {}
    public Peca getPart() { return part; }
    public void setPart(Peca part) { this.part = part; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}
