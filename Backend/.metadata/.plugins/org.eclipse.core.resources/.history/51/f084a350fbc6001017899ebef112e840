package com.foodapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.foodapp.model.FoodItem;
import com.foodapp.repository.FoodRepo;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class FoodController {

    @Autowired
    private FoodRepo foodRepo;

    // READ ALL – used by your frontend
    @GetMapping("/menu")
    public List<FoodItem> getAllItems() {
        return foodRepo.findAll();
    }

    // READ ONE – by ID
    @GetMapping("/menu/{id}")
    public FoodItem getItemById(@PathVariable int id) {
        return foodRepo.findById(id).orElse(null);
    }

    // CREATE – Add new food item
    @PostMapping("/menu")
    public FoodItem addItem(@RequestBody FoodItem item) {
        // simple validation
        if (item.getPrice() <= 0) {
            throw new RuntimeException("Price must be positive");
        }
        return foodRepo.save(item);
    }

    // UPDATE – Edit existing food item
    @PutMapping("/menu/{id}")
    public FoodItem updateItem(@PathVariable int id, @RequestBody FoodItem updated) {
        FoodItem existing = foodRepo.findById(id).orElse(null);
        if (existing == null) {
            throw new RuntimeException("Item not found with id: " + id);
        }

        existing.setName(updated.getName());
        existing.setPrice(updated.getPrice());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());

        return foodRepo.save(existing);
    }

    // DELETE – Remove an item
    @DeleteMapping("/menu/{id}")
    public String deleteItem(@PathVariable int id) {
        if (!foodRepo.existsById(id)) {
            return "Item not found";
        }
        foodRepo.deleteById(id);
        return "Item deleted successfully";
    }
}
