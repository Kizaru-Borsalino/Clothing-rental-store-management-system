package com.rentalshop.controller;

import com.rentalshop.dto.InvoiceCreateForm;
import com.rentalshop.service.InvoiceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff/invoices")
public class StaffInvoiceController {

    private final InvoiceService invoiceService;

    public StaffInvoiceController(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("invoices", invoiceService.findAllInvoices());
        model.addAttribute("rentalSlips", invoiceService.findRentalSlipsWithoutInvoice());
        InvoiceCreateForm form = new InvoiceCreateForm();
        form.setStatus("PAID");
        form.setPaymentMethod("TIEN_MAT");
        model.addAttribute("invoiceForm", form);
        return "staff/invoices/list";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("invoiceForm") InvoiceCreateForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("invoices", invoiceService.findAllInvoices());
            model.addAttribute("rentalSlips", invoiceService.findRentalSlipsWithoutInvoice());
            return "staff/invoices/list";
        }
        try {
            invoiceService.createInvoice(form);
            redirectAttributes.addFlashAttribute("successMessage", "Đã tạo hóa đơn thành công");
            return "redirect:/staff/invoices";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("invoices", invoiceService.findAllInvoices());
            model.addAttribute("rentalSlips", invoiceService.findRentalSlipsWithoutInvoice());
            model.addAttribute("formError", ex.getMessage());
            return "staff/invoices/list";
        }
    }
}
