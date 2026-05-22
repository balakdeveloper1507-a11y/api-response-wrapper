package com.bala.api_response_wrapper.controller;

import com.bala.api_response_wrapper.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/user")
    public ApiResponse<?> getUser(){

        return ApiResponse.builder()
        .success(true)
        .message("User fetched successfully")
        .data(Map.of("id", "1", "Name", "John Wick"))
        .timestamp(LocalDateTime.now())
        .build();
    }
}