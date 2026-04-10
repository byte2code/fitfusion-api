package com.CN.FitFusion.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExerciseDto {
    private String name;
    private String description;
    private int sets;
    private int reps;
}
