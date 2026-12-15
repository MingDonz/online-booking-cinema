
package com.example.userservice.service;

import com.example.userservice.entity.User;
import com.example.userservice.dto.UserResponse;
import com.example.userservice.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserResponse> getAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UserResponse getById(Long id) {

        User user = repository.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Nguoi dung khong ton tai"
                    )
                );

        return toResponse(user);
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
            user.id,
            user.fullName,
            user.email,
            user.phone,
            user.status
        );
    }
}
