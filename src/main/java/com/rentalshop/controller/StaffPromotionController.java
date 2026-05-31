package com.rentalshop.controller;

import com.rentalshop.dto.PromotionForm;
import com.rentalshop.service.PromotionService;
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
@RequestMapping("/staff/promotions")
public class StaffPromotionController {

    private final PromotionService promotionService;

    public StaffPromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }

    @GetMapping
    public String list(Model model) {
        PromotionForm form = new PromotionForm();
        form.setStatus("ACTIVE");
        form.setPromotionType("PERCENT");
        model.addAttribute("promotionForm", form);
        model.addAttribute("promotions", promotionService.findAll());
        return "staff/promotions/list";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("promotionForm") PromotionForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("promotions", promotionService.findAll());
            return "staff/promotions/list";
        }
        try {
            promotionService.create(form);
            redirectAttributes.addFlashAttribute("successMessage", "Đã tạo khuyến mãi thành công");
            return "redirect:/staff/promotions";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("promotions", promotionService.findAll());
            model.addAttribute("formError", ex.getMessage());
            return "staff/promotions/list";
        }
    }
}
