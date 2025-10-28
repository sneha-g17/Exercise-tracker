package com.example.demo.service;

import com.example.demo.model.Exercise;
import com.example.demo.repository.Exerciserepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExerciseService {

    @Autowired
    Exerciserepository exerciserepository;

    // Add exercise
    public Exercise addExercise(Exercise exercise) {
        return exerciserepository.save(exercise);
    }

    // Get all exercises
    public List<Exercise> getAllExercises() {
        return exerciserepository.findAll();
    }

    // Get exercise by ID
    public Exercise getExerciseById(Long id) {
        Optional<Exercise> exercise = exerciserepository.findById(id);
        return exercise.orElse(null);
    }

    // Update exercise by ID
    public Exercise updateExercise(Long id, Exercise updatedExercise) {
        Optional<Exercise> optionalExercise = exerciserepository.findById(id);
        if (optionalExercise.isPresent()) {
            Exercise existing = optionalExercise.get();
            existing.setName(updatedExercise.getName());
            existing.setRoutine(updatedExercise.getRoutine());
            existing.setPushup(updatedExercise.getPushup());
            existing.setSitup(updatedExercise.getSitup());
            existing.setSquat(updatedExercise.getSquat());
            existing.setPullup(updatedExercise.getPullup());
            return exerciserepository.save(existing);
        } else {
            return null;
        }
    }

    // Delete exercise by ID
    public boolean deleteExercise(Long id) {
        if (exerciserepository.existsById(id)) {
            exerciserepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
