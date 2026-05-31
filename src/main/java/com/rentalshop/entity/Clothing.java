package com.rentalshop.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "QUANAO")
public class Clothing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "MAQA")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "MALOAISP", nullable = false)
    private Category category;

    @Column(name = "TENQA", nullable = false, length = 150)
    private String name;

    @Column(name = "KICHCO", length = 20)
    private String size;

    @Column(name = "MAU", length = 50)
    private String color;

    @Column(name = "GIATHUE", nullable = false, precision = 12, scale = 2)
    private BigDecimal rentalPrice;

    @Column(name = "GIATRIGOC", precision = 12, scale = 2)
    private BigDecimal originalValue;

    @Column(name = "GIATRIDENBU", precision = 12, scale = 2)
    private BigDecimal compensationValue;

    @Column(name = "SOLUONGTONG", nullable = false)
    private Integer totalQuantity;

    @Column(name = "TINHTRANG", length = 100)
    private String condition;

    @Column(name = "HINHANH", length = 255)
    private String imagePath;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANGTHAI", nullable = false, length = 20)
    private RecordStatus status = RecordStatus.ACTIVE;
    @Column(name = "VERSION_NO", nullable = false)
    private Long versionNo = 0L;

    @Column(name = "UPDATED_AT", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public BigDecimal getRentalPrice() {
        return rentalPrice;
    }

    public void setRentalPrice(BigDecimal rentalPrice) {
        this.rentalPrice = rentalPrice;
    }

    public BigDecimal getOriginalValue() {
        return originalValue;
    }

    public void setOriginalValue(BigDecimal originalValue) {
        this.originalValue = originalValue;
    }

    public BigDecimal getCompensationValue() {
        return compensationValue;
    }

    public void setCompensationValue(BigDecimal compensationValue) {
        this.compensationValue = compensationValue;
    }

    public Integer getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Integer totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public RecordStatus getStatus() {
        return status;
    }

    public void setStatus(RecordStatus status) {
        this.status = status;
    }

    public Long getVersionNo() {
        return versionNo;
    }

    public void setVersionNo(Long versionNo) {
        this.versionNo = versionNo;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
