package com.restaurant.bai4.service;

import com.restaurant.common.model.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AdminDishService {
    private List<Dish> dishList = new ArrayList<>();

    public AdminDishService() {
        dishList.add(new Dish(1, "Phở bò", 55000.0, true));
        dishList.add(new Dish(2, "Bún chả", 50000.0, true));
        dishList.add(new Dish(3, "Cơm rang dưa bò", 60000.0, false));
    }

    public List<Dish> getAllDishes() {
        return dishList;
    }

    public Dish getDishById(int id) {
        return dishList.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElse(null);
    }
}