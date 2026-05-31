package com.rentalshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "KHACHHANG")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MAKH")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "MATK", nullable = false, unique = true)
    private Account account;

    @Column(name = "HOTEN", nullable = false, length = 100)
    private String fullName;

    @Column(name = "SDT", nullable = false, unique = true, length = 15)
    private String phone;

    @Column(name = "CCCD", nullable = false, unique = true, length = 20)
    private String citizenId;

    @Column(name = "DIACHI", length = 255)
    private String address;

    @Column(name = "DIEMTICHLUY", precision = 12, scale = 2)
    private BigDecimal loyaltyPoints = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    @Column(name = "HANG", nullable = false, length = 20)
    private CustomerRank rank = CustomerRank.NORMAL;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANGTHAI", nullable = false, length = 20)
    private RecordStatus status = RecordStatus.ACTIVE;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Account getAccount() {
        return account;
    }

    public void setAccount(Account account) {
        this.account = account;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String citizenId) {
        this.citizenId = citizenId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public BigDecimal getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void setLoyaltyPoints(BigDecimal loyaltyPoints) {
        this.loyaltyPoints = loyaltyPoints;
    }

    public CustomerRank getRank() {
        return rank;
    }

    public void setRank(CustomerRank rank) {
        this.rank = rank;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }
}
