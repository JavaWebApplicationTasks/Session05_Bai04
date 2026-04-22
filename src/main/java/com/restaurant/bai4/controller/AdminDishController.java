package com.restaurant.bai4.controller;

import com.restaurant.bai4.service.AdminDishService;
import com.restaurant.common.model.Dish;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class AdminDishController {

    private final AdminDishService adminDishService;

    @Autowired
    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    @GetMapping("/bai3/dishes")
    public String list(Model model) {
        model.addAttribute("dishes", adminDishService.getAllDishes());
        return "dish-list";
    }

    @GetMapping("/bai3/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Dish dish = adminDishService.getDishById(id);

        if (dish == null) {
            model.addAttribute("errorMessage", "Không tìm thấy món ăn yêu cầu!");
            model.addAttribute("dishes", adminDishService.getAllDishes());
            return "dish-list";
        }

        model.addAttribute("dish", dish);
        return "edit-dish";
    }
}