package com.rentalshop.controller;

import com.rentalshop.service.InvoiceService;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/staff/reports")
public class StaffReportController {

    private final InvoiceService invoiceService;

    public StaffReportController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping("/revenue")
    public String revenueReport(@RequestParam(name = "fromDate", required = false)
                                @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
                                @RequestParam(name = "toDate", required = false)
                                @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate toDate,
                                Model model) {
        var rows = invoiceService.buildRevenueReport(fromDate, toDate);
        model.addAttribute("rows", rows);
        model.addAttribute("totalRevenue", invoiceService.sumRevenue(rows));
        model.addAttribute("fromDate", fromDate);
        model.addAttribute("toDate", toDate);
        return "staff/reports/revenue";
    }
}
