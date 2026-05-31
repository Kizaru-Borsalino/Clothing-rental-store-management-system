package com.rentalshop.controller;

import com.rentalshop.dto.ClothingForm;
import com.rentalshop.entity.RecordStatus;
import com.rentalshop.service.CategoryService;
import com.rentalshop.service.ClothingService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/staff/clothes")
public class StaffClothingController {

    private static final String LAST_CLOTHES_LATEST_KEY = "staff.clothes.lastLatest";
    private static final String LAST_CLOTHES_CATEGORY_KEY = "staff.clothes.lastCategoryId";
    private static final String LAST_CLOTHES_COUNT_KEY = "staff.clothes.lastCount";

    private final ClothingService clothingService;
    private final CategoryService categoryService;

    public StaffClothingController(ClothingService clothingService, CategoryService categoryService) {
        this.clothingService = clothingService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(@RequestParam(name = "categoryId", required = false) Long categoryId,
                       Model model,
                       HttpSession session) {
        var clothes = clothingService.findAllByCategory(categoryId);
        model.addAttribute("clothes", clothes);
        model.addAttribute("categories", categoryService.findActive());
        model.addAttribute("selectedCategoryId", categoryId);

        boolean suppressNotice = model.containsAttribute("successMessage");
        LocalDateTime currentLatest = clothingService.findLatestUpdatedAt();
        LocalDateTime lastLatest = (LocalDateTime) session.getAttribute(LAST_CLOTHES_LATEST_KEY);
        Long lastCategoryId = (Long) session.getAttribute(LAST_CLOTHES_CATEGORY_KEY);
        Integer lastCount = (Integer) session.getAttribute(LAST_CLOTHES_COUNT_KEY);

        if (!suppressNotice && currentLatest != null && lastLatest != null && currentLatest.isAfter(lastLatest)) {
            if (categoryId != null && lastCategoryId != null && lastCategoryId.equals(categoryId)
                    && lastCount != null && clothes.size() != lastCount) {
                if (clothes.size() > lastCount) {
                    model.addAttribute("infoMessage", "Kết quả lọc vừa có thêm bản ghi mới phù hợp với điều kiện hiện tại.");
                } else {
                    model.addAttribute("infoMessage", "Kết quả lọc vừa thay đổi và một số bản ghi không còn xuất hiện.");
                }
            } else {
                model.addAttribute("infoMessage", "Dữ liệu quần áo vừa được cập nhật. Danh sách đã được làm mới.");
            }
        }

        session.setAttribute(LAST_CLOTHES_LATEST_KEY, currentLatest);
        session.setAttribute(LAST_CLOTHES_CATEGORY_KEY, categoryId);
        session.setAttribute(LAST_CLOTHES_COUNT_KEY, clothes.size());
        return "staff/clothes/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        ClothingForm form = new ClothingForm();
        form.setStatus(RecordStatus.ACTIVE.name());
        model.addAttribute("clothingForm", form);
        model.addAttribute("categories", categoryService.findActive());
        model.addAttribute("statuses", RecordStatus.values());
        return "staff/clothes/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        var clothing = clothingService.getById(id);
        ClothingForm form = new ClothingForm();
        form.setId(clothing.getId());
        form.setCategoryId(clothing.getCategory().getId());
        form.setName(clothing.getName());
        form.setSize(clothing.getSize());
        form.setColor(clothing.getColor());
        form.setRentalPrice(clothing.getRentalPrice());
        form.setOriginalValue(clothing.getOriginalValue());
        form.setCompensationValue(clothing.getCompensationValue());
        form.setTotalQuantity(clothing.getTotalQuantity());
        form.setCondition(clothing.getCondition());
        form.setStatus(clothing.getStatus().name());
        form.setImagePath(clothing.getImagePath());
        form.setVersionNo(clothing.getVersionNo());

        model.addAttribute("clothingForm", form);
        model.addAttribute("categories", categoryService.findActive());
        model.addAttribute("statuses", RecordStatus.values());
        return "staff/clothes/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("clothingForm") ClothingForm form,
                       BindingResult bindingResult,
                       @RequestParam(name = "imageFile", required = false) MultipartFile imageFile,
                       Model model,
                       RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.findActive());
            model.addAttribute("statuses", RecordStatus.values());
            return "staff/clothes/form";
        }
        try {
            clothingService.save(form, imageFile);
            redirectAttributes.addFlashAttribute("successMessage", "Lưu quần áo thành công");
            return "redirect:/staff/clothes";
        } catch (IllegalArgumentException | IllegalStateException ex) {
            model.addAttribute("categories", categoryService.findActive());
            model.addAttribute("statuses", RecordStatus.values());
            model.addAttribute("uploadError", ex.getMessage());
            return "staff/clothes/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        clothingService.softDelete(id);
        redirectAttributes.addFlashAttribute("successMessage", "Đã xóa mềm quần áo");
        return "redirect:/staff/clothes";
    }
}
