package com.example.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor

public class OrderController {

    private final RestTemplate restTemplate;

    @GetMapping("/{orderId}")
    public Map<String,Object> getOrder(@PathVariable String orderId) {
        //Call user-service for user details
        Map<String, Object> user = restTemplate.getForObject("http://user-service/users/1", Map.class);

        return Map.of(
                "orderId", orderId,
                "item", "Laptop",
                "price", 75000,
                "user", user
        );
    }
}
