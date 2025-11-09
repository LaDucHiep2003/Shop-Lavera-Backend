package com.example.shop_LAVERA.Service.Impl;


import com.example.shop_LAVERA.Model.Request.createUserRequest;
import com.example.shop_LAVERA.Model.Response.UserResponse;
import com.example.shop_LAVERA.Repository.Entity.UserEntity;
import com.example.shop_LAVERA.Repository.UserRepository;
import com.example.shop_LAVERA.Service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public UserResponse createUser(createUserRequest createUserRequest) {
        UserEntity userEntity = new UserEntity();
        modelMapper.map(createUserRequest, userEntity);
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
        userEntity.setPassword(passwordEncoder.encode(createUserRequest.getPassword()));
        userEntity.setCreatedAt(new Date());
        userRepository.save(userEntity);

        return modelMapper.map(userEntity, UserResponse.class);
    }
}
