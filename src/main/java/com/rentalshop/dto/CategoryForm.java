package com.rentalshop.dto;

import jakarta.validation.constraints.NotBlank;

public class CategoryForm {
    private Long id;

    @NotBlank(message = "Tên loại không được để trống")
    private String name;

    private String description;
    private String status;
    private Long versionNo;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getVersionNo() { return versionNo; }
    public void setVersionNo(Long versionNo) { this.versionNo = versionNo; }
}
