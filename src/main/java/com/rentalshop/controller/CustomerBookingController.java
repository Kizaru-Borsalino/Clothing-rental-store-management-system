package com.rentalshop.controller;

import com.rentalshop.dto.BookingCreateRequest;
import com.rentalshop.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/customer/bookings")
public class CustomerBookingController {

    private final BookingService bookingService;

    public CustomerBookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String bookingHistory(Authentication authentication, Model model) {
        model.addAttribute("bookings", bookingService.findCustomerBookings(authentication.getName()));
        return "customer/bookings/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        BookingCreateRequest request = bookingService.buildDefaultRequest();
        model.addAttribute("bookingRequest", request);
        return "customer/bookings/create";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("bookingRequest") BookingCreateRequest request,
                       BindingResult bindingResult,
                       Authentication authentication,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            return "customer/bookings/create";
        }
        try {
            bookingService.createBooking(authentication.getName(), request);
            redirectAttributes.addFlashAttribute("successMessage", "Đặt lịch thuê thành công");
            return "redirect:/customer/bookings";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("errorMessage", ex.getMessage());
            return "customer/bookings/create";
        }
    }
}
