package com.rentalshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PHIEUTHUE")
public class RentalSlip {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MAPT")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "MAKH", nullable = false)
    private Customer customer;

    @ManyToOne(optional = false)
    @JoinColumn(name = "MANV", nullable = false)
    private Employee employee;

    @Column(name = "NGAYLAP", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "NGAYTHUE", nullable = false)
    private LocalDate rentDate;

    @Column(name = "NGAYTRADUKIEN", nullable = false)
    private LocalDate expectedReturnDate;

    @Column(name = "NGAYTRATHUCTE")
    private LocalDate actualReturnDate;

    @Column(name = "TIENCOC", precision = 12, scale = 2)
    private BigDecimal deposit;

    @Column(name = "TONGTIEN", precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "HINHTHUCTHUE", nullable = false, length = 30)
    private String rentalMethod;

    @Column(name = "TRANGTHAI", nullable = false, length = 20)
    private String status;

    @ManyToOne
    @JoinColumn(name = "MAKHUYENMAI")
    private Promotion promotion;

    @Column(name = "MUCGIAMGIA", precision = 12, scale = 2)
    private BigDecimal discountAmount;

    @OneToMany(mappedBy = "rentalSlip")
    private List<RentalSlipDetail> details = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDate getRentDate() { return rentDate; }
    public void setRentDate(LocalDate rentDate) { this.rentDate = rentDate; }
    public LocalDate getExpectedReturnDate() { return expectedReturnDate; }
    public void setExpectedReturnDate(LocalDate expectedReturnDate) { this.expectedReturnDate = expectedReturnDate; }
    public LocalDate getActualReturnDate() { return actualReturnDate; }
    public void setActualReturnDate(LocalDate actualReturnDate) { this.actualReturnDate = actualReturnDate; }
    public BigDecimal getDeposit() { return deposit; }
    public void setDeposit(BigDecimal deposit) { this.deposit = deposit; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getRentalMethod() { return rentalMethod; }
    public void setRentalMethod(String rentalMethod) { this.rentalMethod = rentalMethod; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Promotion getPromotion() { return promotion; }
    public void setPromotion(Promotion promotion) { this.promotion = promotion; }
    public BigDecimal getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(BigDecimal discountAmount) { this.discountAmount = discountAmount; }
    public List<RentalSlipDetail> getDetails() { return details; }
    public void setDetails(List<RentalSlipDetail> details) { this.details = details; }
}
