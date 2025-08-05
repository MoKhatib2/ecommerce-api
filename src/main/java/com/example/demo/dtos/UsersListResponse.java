package com.example.demo.dtos;

import com.example.demo.models.User;

import java.util.List;

public record UsersListResponse(int totalUsers, MetaData metadata, List<User> users) {
}
