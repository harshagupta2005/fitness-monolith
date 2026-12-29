package com.project.fitness.controller;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.service.ActivityService;
import com.project.fitness.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final ActivityService activityService;
    private final UserService userService;

    @PostMapping("/register")
    //public ResponseEntity<ActivityResponse> trackActivity (@RequestBody ActivityRequest request){
    public ResponseEntity<UserResponse> registerUser(@RequestBody RegisterRequest request){
        return ResponseEntity.ok(userService.register(request));
         // return ResponseEntity.ok(activityService.trackactivity(request));
       }

      @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader(value = "X-User-ID") String userId){
        return ResponseEntity.ok(activityService.getUserActivities(userId)) ;
       }


}
