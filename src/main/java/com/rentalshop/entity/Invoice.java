package com.rentalshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "HOADON")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MAHD")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "MAPT", nullable = false, unique = true)
    private RentalSlip rentalSlip;

    @Column(name = "NGAYLAP", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "TONGTIEN", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "PHUONGTHUCTT", nullable = false, length = 50)
    private String paymentMethod;

    @Column(name = "TRANGTHAI", nullable = false, length = 20)
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public RentalSlip getRentalSlip() { return rentalSlip; }
    public void setRentalSlip(RentalSlip rentalSlip) { this.rentalSlip = rentalSlip; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
