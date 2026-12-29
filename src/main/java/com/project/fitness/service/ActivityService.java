package com.project.fitness.service;


import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.User;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor


public class ActivityService{
    private final ActivityRepository activityRepository;  //" The activity service will communicate  with the datBase with the help of respository to save and retrieve activites"
    private final UserRepository userRepository; // Having a User repository is necessary because we are retrieving user here that why we use userRespositay.

    public ActivityResponse trackactivity(ActivityRequest request) {    //" In Track Activity we Define  the bunissesss Logic with the help of which activity tracked and stored at the DataBase Level"
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("Invaild User:" + request.getUserId()));


        Activity activity = Activity.builder()
                .type(request.getType())
                .duration(request.getDuration())          // All the 25 - 33 Activity Creation hai
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .user(user)

                .build();
        Activity savedActivity =  activityRepository.save(activity);  //(activity) this is object of Activity
        return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity activity) {
        ActivityResponse response = new ActivityResponse();
        response.setId(activity.getId());
        response.setUserId(activity.getUser().getId());
        response.setType(activity.getType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setCreatedAt(activity.getCreateAt());
        response.setUpdatedAt(activity.getUpdateAt());
        return response;


    }


    public List<ActivityResponse> getUserActivities(String userId) {
        // Logoic
        List<Activity> activityList = activityRepository.findByUserId(userId);
        return activityList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }
}
