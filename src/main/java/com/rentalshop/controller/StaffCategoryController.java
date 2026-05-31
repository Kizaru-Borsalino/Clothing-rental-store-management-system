package com.rentalshop.controller;

import com.rentalshop.dto.CategoryForm;
import com.rentalshop.entity.RecordStatus;
import com.rentalshop.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff/categories")
public class StaffCategoryController {

    private static final String LAST_CATEGORY_LATEST_KEY = "staff.categories.lastLatest";

    private final CategoryService categoryService;

    public StaffCategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model, HttpSession session) {
        model.addAttribute("categories", categoryService.findAll());

        boolean suppressNotice = model.containsAttribute("successMessage");
        LocalDateTime currentLatest = categoryService.findLatestUpdatedAt();
        LocalDateTime lastLatest = (LocalDateTime) session.getAttribute(LAST_CATEGORY_LATEST_KEY);

        if (!suppressNotice && currentLatest != null && lastLatest != null && currentLatest.isAfter(lastLatest)) {
            model.addAttribute("infoMessage", "Dữ liệu loại quần áo vừa được cập nhật. Danh sách đã được làm mới.");
        }

        session.setAttribute(LAST_CATEGORY_LATEST_KEY, currentLatest);
        return "staff/categories/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        CategoryForm form = new CategoryForm();
        form.setStatus(RecordStatus.ACTIVE.name());
        model.addAttribute("categoryForm", form);
        model.addAttribute("statuses", RecordStatus.values());
        return "staff/categories/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var category = categoryService.getById(id);
        CategoryForm form = new CategoryForm();
        form.setId(category.getId());
        form.setName(category.getName());
        form.setDescription(category.getDescription());
        form.setStatus(category.getStatus().name());
        form.setVersionNo(category.getVersionNo());
        model.addAttribute("categoryForm", form);
        model.addAttribute("statuses", RecordStatus.values());
        return "staff/categories/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("categoryForm") CategoryForm form,
                       BindingResult bindingResult,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", RecordStatus.values());
            return "staff/categories/form";
        }
        try {
            categoryService.save(form);
            redirectAttributes.addFlashAttribute("successMessage", "Lưu loại quần áo thành công");
            return "redirect:/staff/categories";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("statuses", RecordStatus.values());
            model.addAttribute("formError", ex.getMessage());
            return "staff/categories/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        categoryService.softDelete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa mềm loại quần áo");
        return "redirect:/staff/categories";
    }
}
