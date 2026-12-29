package com.project.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class RecommendationRequest {
    private String userId;   //kis User ke aganist Recommendation hai
    private String activityId;   // ki Activtity ke aganist Recommendation hai
    private List<String> improvements;
    private List<String> suggestions;
    private List<String>  safety;


}
