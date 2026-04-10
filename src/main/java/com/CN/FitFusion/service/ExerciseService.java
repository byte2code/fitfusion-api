package com.CN.FitFusion.service;


import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.ExerciseDto;
import com.CN.FitFusion.exception.ExerciseNotFoundException;
import com.CN.FitFusion.exception.UserNotFoundException;
import com.CN.FitFusion.model.Exercise;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.repository.ExerciseRepository;
import com.CN.FitFusion.repository.UserRepository;

@Service
public class ExerciseService {

    @Autowired
    private ExerciseRepository exerciseRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Exercise> getAllExercises() {
        return exerciseRepository.findAll();
    }

    public Exercise getExerciseById(Long id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new ExerciseNotFoundException("Exercise not found with ID: " + id));
    }

    @Transactional
    public Exercise createExercise(ExerciseDto exerciseDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
        Exercise exercise = Exercise.builder()
                .name(exerciseDto.getName())
                .description(exerciseDto.getDescription())
                .sets(exerciseDto.getSets())
                .reps(exerciseDto.getReps())
                .user(user)
                .build();
        return exerciseRepository.save(exercise);
    }

    @Transactional
    public Exercise updateExercise(Long id, ExerciseDto exerciseDto) {
        Exercise existingExercise = getExerciseById(id);
        existingExercise.setName(exerciseDto.getName());
        existingExercise.setDescription(exerciseDto.getDescription());
        existingExercise.setSets(exerciseDto.getSets());
        existingExercise.setReps(exerciseDto.getReps());
        return exerciseRepository.save(existingExercise);
    }

    @Transactional
    public void deleteExercise(Long id) {
        Exercise exercise = getExerciseById(id);
        exerciseRepository.delete(exercise);
    }
}
