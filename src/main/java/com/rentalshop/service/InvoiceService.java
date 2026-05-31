package com.rentalshop.service;

import com.rentalshop.dto.InvoiceCreateForm;
import com.rentalshop.dto.RevenueReportRow;
import com.rentalshop.entity.Invoice;
import com.rentalshop.entity.RentalSlip;
import com.rentalshop.repository.InvoiceRepository;
import com.rentalshop.repository.RentalSlipRepository;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    private final RentalSlipRepository rentalSlipRepository;
    private final InvoiceRepository invoiceRepository;
    private final DataSource dataSource;

    public InvoiceService(RentalSlipRepository rentalSlipRepository,
                          InvoiceRepository invoiceRepository,
                          DataSource dataSource) {
        this.rentalSlipRepository = rentalSlipRepository;
        this.invoiceRepository = invoiceRepository;
        this.dataSource = dataSource;
    }

    public List<RentalSlip> findRentalSlipsWithoutInvoice() {
        return rentalSlipRepository.findAllByOrderByIdDesc().stream()
                .filter(item -> !invoiceRepository.existsByRentalSlip_Id(item.getId()))
                .collect(Collectors.toList());
    }

    public void createInvoice(InvoiceCreateForm form) {
        try (Connection connection = dataSource.getConnection();
             CallableStatement cs = connection.prepareCall("{call SP_TAO_HOADON(?,?,?,?)}")) {
            cs.setLong(1, form.getRentalSlipId());
            cs.setString(2, normalize(form.getPaymentMethod(), "TIEN_MAT"));
            cs.setString(3, normalize(form.getStatus(), "PAID"));
            cs.registerOutParameter(4, Types.NUMERIC);
            cs.execute();
        } catch (SQLException ex) {
            throw new IllegalStateException(resolveMessage(ex), ex);
        }
    }

    public List<Invoice> findAllInvoices() {
        return invoiceRepository.findAllByOrderByIdDesc();
    }

    public List<RevenueReportRow> buildRevenueReport(LocalDate fromDate, LocalDate toDate) {
        List<Invoice> invoices;
        if (fromDate != null && toDate != null) {
            invoices = invoiceRepository.findByCreatedAtBetweenOrderByIdDesc(fromDate.atStartOfDay(), toDate.atTime(LocalTime.MAX));
        } else {
            invoices = invoiceRepository.findAllByOrderByIdDesc();
        }

        List<RevenueReportRow> rows = new ArrayList<>();
        for (Invoice invoice : invoices) {
            RevenueReportRow row = new RevenueReportRow();
            row.setInvoiceId(invoice.getId());
            row.setRentalSlipId(invoice.getRentalSlip().getId());
            row.setCustomerName(invoice.getRentalSlip().getCustomer().getFullName());
            row.setPaymentMethod(invoice.getPaymentMethod());
            row.setStatus(invoice.getStatus());
            row.setTotalAmount(invoice.getTotalAmount());
            row.setCreatedAt(invoice.getCreatedAt());
            rows.add(row);
        }
        return rows;
    }

    public BigDecimal sumRevenue(List<RevenueReportRow> rows) {
        return rows.stream()
                .map(RevenueReportRow::getTotalAmount)
                .filter(v -> v != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private String normalize(String value, String fallback) {
        if (value == null || value.isBlank()) {
            return fallback;
        }
        return value.trim().toUpperCase();
    }

    private String resolveMessage(SQLException ex) {
        String message = ex.getMessage();
        if (message == null || message.isBlank()) {
            return "Không thể tạo hóa đơn";
        }
        if (message.contains("ORA-20081")) return "Phiếu thuê không tồn tại";
        if (message.contains("ORA-20082")) return "Phiếu thuê này đã có hóa đơn";
        return message;
    }
}
