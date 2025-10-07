package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.feign.UserClient;
import com.example.demo.model.User;

@Service
public class OrderServiceImpl implements OrderService {

    private final UserClient userClient;

    public OrderServiceImpl(UserClient userClient) {
        this.userClient = userClient;
    }

    @Override
    public User fetchUserDetails(Long userId) {
        return userClient.getUserById(userId);
    }
}
