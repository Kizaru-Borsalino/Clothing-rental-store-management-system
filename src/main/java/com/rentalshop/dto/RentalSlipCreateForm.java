package com.rentalshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RentalSlipCreateForm {

    @NotNull
    private Long bookingId;

    @NotBlank(message = "Hình thức thuê không được để trống")
    private String rentalMethod;

    @NotBlank(message = "Trạng thái phiếu thuê không được để trống")
    private String status;

    private Long promotionId;

    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }
    public String getRentalMethod() { return rentalMethod; }
    public void setRentalMethod(String rentalMethod) { this.rentalMethod = rentalMethod; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Long getPromotionId() { return promotionId; }
    public void setPromotionId(Long promotionId) { this.promotionId = promotionId; }
}
