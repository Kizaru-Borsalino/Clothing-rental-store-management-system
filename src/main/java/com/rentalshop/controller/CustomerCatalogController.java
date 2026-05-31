package com.rentalshop.controller;

import com.rentalshop.service.CategoryService;
import com.rentalshop.service.ClothingService;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/customer/catalog")
public class CustomerCatalogController {

    private static final String LAST_CUSTOMER_CATALOG_LATEST_KEY = "customer.catalog.lastLatest";
    private static final String LAST_CUSTOMER_CATALOG_CATEGORY_KEY = "customer.catalog.lastCategoryId";
    private static final String LAST_CUSTOMER_CATALOG_COUNT_KEY = "customer.catalog.lastCount";

    private final ClothingService clothingService;
    private final CategoryService categoryService;

    public CustomerCatalogController(ClothingService clothingService, CategoryService categoryService) {
        this.clothingService = clothingService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String catalog(@RequestParam(name = "categoryId", required = false) Long categoryId,
                          Model model,
                          HttpSession session) {
        var clothes = clothingService.findActiveByCategory(categoryId);
        model.addAttribute("clothes", clothes);
        model.addAttribute("categories", categoryService.findActive());
        model.addAttribute("selectedCategoryId", categoryId);

        LocalDateTime currentLatest = clothingService.findLatestUpdatedAt();
        LocalDateTime lastLatest = (LocalDateTime) session.getAttribute(LAST_CUSTOMER_CATALOG_LATEST_KEY);
        Long lastCategoryId = (Long) session.getAttribute(LAST_CUSTOMER_CATALOG_CATEGORY_KEY);
        Integer lastCount = (Integer) session.getAttribute(LAST_CUSTOMER_CATALOG_COUNT_KEY);

        if (currentLatest != null && lastLatest != null && currentLatest.isAfter(lastLatest)) {
            if (categoryId != null && lastCategoryId != null && lastCategoryId.equals(categoryId)
                    && lastCount != null && clothes.size() != lastCount) {
                if (clothes.size() > lastCount) {
                    model.addAttribute("infoMessage", "Có mẫu quần áo mới phù hợp với bộ lọc hiện tại.");
                } else {
                    model.addAttribute("infoMessage", "Kết quả lọc vừa thay đổi và một số mẫu không còn hiển thị.");
                }
            } else {
                model.addAttribute("infoMessage", "Danh mục vừa được cập nhật. Dữ liệu hiển thị đã được làm mới.");
            }
        }

        session.setAttribute(LAST_CUSTOMER_CATALOG_LATEST_KEY, currentLatest);
        session.setAttribute(LAST_CUSTOMER_CATALOG_CATEGORY_KEY, categoryId);
        session.setAttribute(LAST_CUSTOMER_CATALOG_COUNT_KEY, clothes.size());
        return "customer/catalog/list";
    }
}
