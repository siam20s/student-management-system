package com.student.demo.service;

import com.student.demo.model.Meal;
import com.student.demo.repository.MealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MealService {

    @Autowired
    private MealRepository mealRepository;

    public List<Meal> findAll() {
        return mealRepository.findAll();
    }

    public Meal findById(Long id) {
        return mealRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Meal not found"));
    }

    public Meal save(Meal meal) {
        return mealRepository.save(meal);
    }

    public void delete(Long id) {
        mealRepository.deleteById(id);
    }
}