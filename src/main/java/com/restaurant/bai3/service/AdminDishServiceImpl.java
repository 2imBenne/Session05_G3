package com.restaurant.bai3.service;

import com.restaurant.bai3.model.Dish;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AdminDishServiceImpl implements AdminDishService {
    private final Map<Long, Dish> dishStore = new ConcurrentHashMap<>();

    public AdminDishServiceImpl() {
        dishStore.put(1L, new Dish(1L, "Pho Bo", new BigDecimal("50000")));
        dishStore.put(2L, new Dish(2L, "Com Ga", new BigDecimal("45000")));
        dishStore.put(3L, new Dish(3L, "Bun Cha", new BigDecimal("55000")));
        dishStore.put(10L, new Dish(10L, "Lau Thai", new BigDecimal("220000")));
    }

    @Override
    public List<Dish> findAll() {
        List<Dish> dishes = new ArrayList<>(dishStore.values());
        dishes.sort(Comparator.comparing(Dish::getId));
        return dishes;
    }

    @Override
    public Optional<Dish> findById(Long id) {
        return Optional.ofNullable(dishStore.get(id));
    }

    @Override
    public boolean updateDish(Long id, String name, BigDecimal price) {
        Dish currentDish = dishStore.get(id);
        if (currentDish == null) {
            return false;
        }
        currentDish.setName(name);
        currentDish.setPrice(price);
        return true;
    }
}
