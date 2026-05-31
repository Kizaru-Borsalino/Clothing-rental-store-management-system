package com.rentalshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "CHITIETPHIEUTHUE")
public class RentalSlipDetail {

    @EmbeddedId
    private RentalSlipDetailId id = new RentalSlipDetailId();

    @ManyToOne(optional = false)
    @MapsId("rentalSlipId")
    @JoinColumn(name = "MAPT", nullable = false)
    private RentalSlip rentalSlip;

    @ManyToOne(optional = false)
    @MapsId("clothingId")
    @JoinColumn(name = "MAQA", nullable = false)
    private Clothing clothing;

    @Column(name = "DONGIATHUE", nullable = false, precision = 12, scale = 2)
    private BigDecimal rentalUnitPrice;

    @Column(name = "SOLUONG", nullable = false)
    private Integer quantity;

    @Column(name = "THANHTIEN", nullable = false, precision = 12, scale = 2)
    private BigDecimal lineTotal;

    @Column(name = "TINHTRANGTRUOC", length = 100)
    private String conditionBefore;

    @Column(name = "TINHTRANGSAU", length = 100)
    private String conditionAfter;

    @Column(name = "PHIHONG", precision = 12, scale = 2)
    private BigDecimal damageFee;

    public RentalSlipDetailId getId() { return id; }
    public void setId(RentalSlipDetailId id) { this.id = id; }
    public RentalSlip getRentalSlip() { return rentalSlip; }
    public void setRentalSlip(RentalSlip rentalSlip) { this.rentalSlip = rentalSlip; }
    public Clothing getClothing() { return clothing; }
    public void setClothing(Clothing clothing) { this.clothing = clothing; }
    public BigDecimal getRentalUnitPrice() { return rentalUnitPrice; }
    public void setRentalUnitPrice(BigDecimal rentalUnitPrice) { this.rentalUnitPrice = rentalUnitPrice; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getLineTotal() { return lineTotal; }
    public void setLineTotal(BigDecimal lineTotal) { this.lineTotal = lineTotal; }
    public String getConditionBefore() { return conditionBefore; }
    public void setConditionBefore(String conditionBefore) { this.conditionBefore = conditionBefore; }
    public String getConditionAfter() { return conditionAfter; }
    public void setConditionAfter(String conditionAfter) { this.conditionAfter = conditionAfter; }
    public BigDecimal getDamageFee() { return damageFee; }
    public void setDamageFee(BigDecimal damageFee) { this.damageFee = damageFee; }
}
