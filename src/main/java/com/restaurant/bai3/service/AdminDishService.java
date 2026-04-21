package com.restaurant.bai3.service;

import com.restaurant.bai3.model.Dish;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface AdminDishService {
    List<Dish> findAll();

    Optional<Dish> findById(Long id);

    boolean updateDish(Long id, String name, BigDecimal price);
}
