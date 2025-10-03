package com.example.demo.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repo.UserRepo;
import com.example.demo.entityClass.UserEntity;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public List<UserEntity> getAllUsers() {
        return userRepo.findAll();
    }

    public UserEntity getUserById(Integer id) {
        return userRepo.findById(id).orElse(null);
    }

    public UserEntity addUser(UserEntity user) {
        return userRepo.save(user);
    }
}
