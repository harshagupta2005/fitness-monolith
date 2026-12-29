package com.project.fitness.service;

import com.project.fitness.dto.RegisterRequest;
import com.project.fitness.dto.UserResponse;
import com.project.fitness.model.User;
import com.project.fitness.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;

import java.util.List;

@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;
    public UserResponse register (RegisterRequest request){
        User user = User.builder()
                .email(request.getEmail())
                .firstName(request.getFirstName())         //BuilderPattern
                .lastName(request.getLastName())
                .password(request.getPassword())
                .build();

      /*  User user = new User(          // use constructor
        null,
        request.getEmail(),
                request.getPassword(),
                request.getFirstName(),
                request.getLastName(),
                Instant.parse("2026-12-04T05:52:53.587Z")
                        .atZone(ZoneOffset.UTC)
                        .toLocalDateTime(),
                Instant.parse("2026-12-04T05:52:53.587Z")
                        .atZone(ZoneOffset.UTC)
                        .toLocalDateTime(),
                List.of(),
                List.of()
        );*/

        User savedUser = userRepository.save(user);

        return mapToResponse(savedUser); // humen yaha pe zeurat hai user_reponse ki

    }

    private UserResponse mapToResponse(User savedUser) {   //main work User class covert into UserResponse
        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setPassword(savedUser.getPassword());
        response.setEmail(savedUser.getEmail());
        response.setCreateAt(savedUser.getCreateAt());
        response.setUpdateAt(savedUser.getUpdateAt());
        return response;

    }

    public Object getUserActivities(String userId) {
        return null;
    }
}
