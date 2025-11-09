package com.example.shop_LAVERA.Service;

import com.example.shop_LAVERA.Model.Request.createUserRequest;
import com.example.shop_LAVERA.Model.Response.UserResponse;

public interface UserService {
   UserResponse createUser(createUserRequest createUserRequest);
}
