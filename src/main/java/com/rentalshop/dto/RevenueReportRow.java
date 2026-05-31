package com.rentalshop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class RevenueReportRow {

    private Long invoiceId;
    private Long rentalSlipId;
    private String customerName;
    private String paymentMethod;
    private String status;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;

    public Long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(Long invoiceId) { this.invoiceId = invoiceId; }
    public Long getRentalSlipId() { return rentalSlipId; }
    public void setRentalSlipId(Long rentalSlipId) { this.rentalSlipId = rentalSlipId; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
