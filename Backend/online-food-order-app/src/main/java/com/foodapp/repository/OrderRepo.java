package com.foodapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foodapp.model.OrderEntity;

public interface OrderRepo extends JpaRepository<OrderEntity, Integer> {
}