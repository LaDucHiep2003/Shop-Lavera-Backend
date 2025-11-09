package com.example.shop_LAVERA.Service;

import com.example.shop_LAVERA.Model.Request.AuthRequest;
import com.example.shop_LAVERA.Model.Response.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest authRequest);
}
