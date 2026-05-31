package com.rentalshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class InvoiceCreateForm {

    @NotNull
    private Long rentalSlipId;

    @NotBlank(message = "Phương thức thanh toán không được để trống")
    private String paymentMethod;

    @NotBlank(message = "Trạng thái hóa đơn không được để trống")
    private String status;

    public Long getRentalSlipId() { return rentalSlipId; }
    public void setRentalSlipId(Long rentalSlipId) { this.rentalSlipId = rentalSlipId; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
