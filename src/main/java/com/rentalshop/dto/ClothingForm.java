package com.rentalshop.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class ClothingForm {

    private Long id;

    @NotNull(message = "Chọn loại quần áo")
    private Long categoryId;

    @NotBlank(message = "Tên quần áo không được để trống")
    private String name;

    private String size;
    private String color;

    @NotNull(message = "Giá thuê không được để trống")
    @DecimalMin(value = "0.0", inclusive = false, message = "Giá thuê phải lớn hơn 0")
    private BigDecimal rentalPrice;

    @DecimalMin(value = "0.0", inclusive = true, message = "Giá trị gốc không âm")
    private BigDecimal originalValue;

    @DecimalMin(value = "0.0", inclusive = true, message = "Giá trị đền bù không âm")
    private BigDecimal compensationValue;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 0, message = "Số lượng phải từ 0 trở lên")
    private Integer totalQuantity;

    private String condition;
    private String status;
    private String imagePath;
    private Long versionNo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public BigDecimal getRentalPrice() { return rentalPrice; }
    public void setRentalPrice(BigDecimal rentalPrice) { this.rentalPrice = rentalPrice; }
    public BigDecimal getOriginalValue() { return originalValue; }
    public void setOriginalValue(BigDecimal originalValue) { this.originalValue = originalValue; }
    public BigDecimal getCompensationValue() { return compensationValue; }
    public void setCompensationValue(BigDecimal compensationValue) { this.compensationValue = compensationValue; }
    public Integer getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(Integer totalQuantity) { this.totalQuantity = totalQuantity; }
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    public Long getVersionNo() { return versionNo; }
    public void setVersionNo(Long versionNo) { this.versionNo = versionNo; }
}
