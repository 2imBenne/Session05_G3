package com.restaurant.bai3.controller;

import com.restaurant.bai3.model.Dish;
import com.restaurant.bai3.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/bai3")
public class AdminDishController {
    private final AdminDishService adminDishService;

    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    @GetMapping({"", "/", "/dishes"})
    public String dishList(Model model) {
        model.addAttribute("dishes", adminDishService.findAll());
        return "dish-list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Dish> dishOpt = adminDishService.findById(id);
        if (dishOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }
        model.addAttribute("dish", dishOpt.get());
        return "edit-dish";
    }

    @PostMapping("/edit/{id}")
    public String updateDish(@PathVariable Long id, @ModelAttribute("dish") Dish dish, RedirectAttributes redirectAttributes) {
        boolean updated = adminDishService.updateDish(id, dish.getName(), dish.getPrice());
        if (!updated) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            return "redirect:/bai3/dishes";
        }
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật món ăn thành công!");
        return "redirect:/bai3/dishes";
    }
}
