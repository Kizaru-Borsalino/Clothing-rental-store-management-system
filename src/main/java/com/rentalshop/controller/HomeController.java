package com.rentalshop.controller;

import com.rentalshop.service.CategoryService;
import com.rentalshop.service.ClothingService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ClothingService clothingService;
    private final CategoryService categoryService;

    public HomeController(ClothingService clothingService, CategoryService categoryService) {
        this.clothingService = clothingService;
        this.categoryService = categoryService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Trang chủ");
        model.addAttribute("clothingCount", clothingService.countAll());
        model.addAttribute("activeClothes", clothingService.findActive().size());
        model.addAttribute("categoryCount", categoryService.findActive().size());
        return "home";
    }

    @GetMapping("/redirect-after-login")
    public String redirectAfterLogin(Authentication authentication) {
        if (authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_STAFF"))) {
            return "redirect:/staff/clothes";
        }
        return "redirect:/customer/catalog";
    }
}
