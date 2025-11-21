package com.foodapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.foodapp.model.OrderEntity;
import com.foodapp.repository.OrderRepo;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private OrderRepo orderRepo;

    @PostMapping("/order")
    public String placeOrder(@RequestBody OrderEntity order) {
        orderRepo.save(order);
        return "Order Placed Successfully";
    }
}
