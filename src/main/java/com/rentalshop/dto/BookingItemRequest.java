package com.rentalshop.dto;

public class BookingItemRequest {
    private Long clothingId;
    private String clothingName;
    private Integer availableQuantity;
    private Integer quantity;

    public Long getClothingId() { return clothingId; }
    public void setClothingId(Long clothingId) { this.clothingId = clothingId; }
    public String getClothingName() { return clothingName; }
    public void setClothingName(String clothingName) { this.clothingName = clothingName; }
    public Integer getAvailableQuantity() { return availableQuantity; }
    public void setAvailableQuantity(Integer availableQuantity) { this.availableQuantity = availableQuantity; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
