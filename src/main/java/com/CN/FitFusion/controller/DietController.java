package com.CN.FitFusion.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.CN.FitFusion.dto.DietDto;
import com.CN.FitFusion.model.Diet;
import com.CN.FitFusion.service.DietService;

@RestController
@RequestMapping("/diet")
public class DietController {

    @Autowired
    private DietService dietService;

    @PreAuthorize("hasRole('TRAINER')")
    @GetMapping("/all")
    public ResponseEntity<List<Diet>> getAllDiets() {
        return ResponseEntity.ok(dietService.getAllDiets());
    }

    @PreAuthorize("hasRole('TRAINER')")
    @GetMapping("/{id}")
    public ResponseEntity<Diet> getDietById(@PathVariable Long id) {
        return ResponseEntity.ok(dietService.getDietById(id));
    }

    @PreAuthorize("hasRole('TRAINER')")
    @PostMapping("/create/{userId}")
    public ResponseEntity<Diet> createDiet(@RequestBody DietDto dietDto, @PathVariable Long userId) {
        Diet diet = dietService.createDiet(dietDto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(diet);
    }

    @PreAuthorize("hasRole('TRAINER')")
    @PutMapping("/{id}")
    public ResponseEntity<Diet> updateDiet(@RequestBody DietDto dietDto, @PathVariable Long id) {
        Diet diet = dietService.updateDiet(id, dietDto);
        return ResponseEntity.ok(diet);
    }

    @PreAuthorize("hasRole('TRAINER')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiet(@PathVariable Long id) {
        dietService.deleteDiet(id);
        return ResponseEntity.ok().build();
    }
}

