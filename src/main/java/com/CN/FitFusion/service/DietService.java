package com.CN.FitFusion.service;


import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CN.FitFusion.dto.DietDto;
import com.CN.FitFusion.exception.DietNotFoundException;
import com.CN.FitFusion.exception.UserNotFoundException;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.model.User;
import com.CN.FitFusion.repository.DietRepository;
import com.CN.FitFusion.repository.UserRepository;

@Service
public class DietService {

    @Autowired
    private DietRepository dietRepository;

    @Autowired
    private UserRepository userRepository;

    public List<Diet> getAllDiets() {
        return dietRepository.findAll();
    }

    public Diet getDietById(Long id) {
        return dietRepository.findById(id)
                .orElseThrow(() -> new DietNotFoundException("Diet not found with ID: " + id));
    }

    @Transactional
    public Diet createDiet(DietDto dietDto, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with ID: " + userId));
        Diet diet = Diet.builder()
                .name(dietDto.getName())
                .description(dietDto.getDescription())
                .user(user)
                .build();
        return dietRepository.save(diet);
    }

    @Transactional
    public Diet updateDiet(Long id, DietDto dietDto) {
        Diet existingDiet = getDietById(id);
        existingDiet.setName(dietDto.getName());
        existingDiet.setDescription(dietDto.getDescription());
        return dietRepository.save(existingDiet);
    }

    @Transactional
    public void deleteDiet(Long id) {
        Diet diet = getDietById(id);
        dietRepository.delete(diet);
    }
}

