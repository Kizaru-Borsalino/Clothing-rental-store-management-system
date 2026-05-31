package com.rentalshop.controller;

import com.rentalshop.service.RentalSlipService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/staff/rentals")
public class StaffRentalSlipController {

    private final RentalSlipService rentalSlipService;

    public StaffRentalSlipController(RentalSlipService rentalSlipService) {
        this.rentalSlipService = rentalSlipService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("rentalSlips", rentalSlipService.findAll());
        return "staff/rentals/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("rentalSlip", rentalSlipService.getById(id));
        return "staff/rentals/detail";
    }
}
