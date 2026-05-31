package com.rentalshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "PROMOTION")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MAKHUYENMAI")
    private Long id;

    @Column(name = "TENKHUYENMAI", nullable = false, length = 150)
    private String name;

    @Column(name = "NGAYBATDAU", nullable = false)
    private LocalDate startDate;

    @Column(name = "NGAYKETTHUC", nullable = false)
    private LocalDate endDate;

    @Column(name = "LOAIKHUYENMAI", nullable = false, length = 20)
    private String promotionType;

    @Column(name = "GIATRI", nullable = false, precision = 12, scale = 2)
    private BigDecimal value;

    @Column(name = "TRANGTHAI", nullable = false, length = 20)
    private String status;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public String getPromotionType() { return promotionType; }
    public void setPromotionType(String promotionType) { this.promotionType = promotionType; }
    public BigDecimal getValue() { return value; }
    public void setValue(BigDecimal value) { this.value = value; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
