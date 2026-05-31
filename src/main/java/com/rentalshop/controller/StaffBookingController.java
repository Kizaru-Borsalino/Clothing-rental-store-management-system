package com.rentalshop.controller;

import com.rentalshop.dto.RentalSlipCreateForm;
import com.rentalshop.service.BookingService;
import com.rentalshop.service.PromotionService;
import com.rentalshop.service.RentalSlipService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff/bookings")
public class StaffBookingController {

    private final BookingService bookingService;
    private final RentalSlipService rentalSlipService;
    private final PromotionService promotionService;

    public StaffBookingController(BookingService bookingService,
                                 RentalSlipService rentalSlipService,
                                 PromotionService promotionService) {
        this.bookingService = bookingService;
        this.rentalSlipService = rentalSlipService;
        this.promotionService = promotionService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("bookings", bookingService.findPendingBookings());
        return "staff/bookings/list";
    }

    @GetMapping("/{id}/create-rental")
    public String createRentalForm(@PathVariable Long id, Model model) {
        var booking = rentalSlipService.getBookingForCreate(id);
        RentalSlipCreateForm form = new RentalSlipCreateForm();
        form.setBookingId(booking.getId());
        form.setRentalMethod("TRUC_TIEP");
        form.setStatus("DANG_THUE");
        model.addAttribute("booking", booking);
        model.addAttribute("rentalSlipForm", form);
        model.addAttribute("promotions", promotionService.findActiveToday());
        return "staff/bookings/create-rental";
    }

    @PostMapping("/create-rental")
    public String createRental(@Valid @ModelAttribute("rentalSlipForm") RentalSlipCreateForm form,
                               BindingResult bindingResult,
                               Authentication authentication,
                               Model model,
                               RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("booking", rentalSlipService.getBookingForCreate(form.getBookingId()));
            model.addAttribute("promotions", promotionService.findActiveToday());
            return "staff/bookings/create-rental";
        }
        try {
            rentalSlipService.createFromBooking(authentication.getName(), form);
            redirectAttributes.addFlashAttribute("successMessage", "Đã tạo phiếu thuê từ booking thành công");
            return "redirect:/staff/rentals";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("booking", rentalSlipService.getBookingForCreate(form.getBookingId()));
            model.addAttribute("promotions", promotionService.findActiveToday());
            model.addAttribute("formError", ex.getMessage());
            return "staff/bookings/create-rental";
        }
    }
}
