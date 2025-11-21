package com.foodapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foodapp.model.FoodItem;

public interface FoodRepo extends JpaRepository<FoodItem, Integer> {
}
