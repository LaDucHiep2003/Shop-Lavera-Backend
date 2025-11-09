package com.example.shop_LAVERA.API;

import com.example.shop_LAVERA.Model.ApiResponse;
import com.example.shop_LAVERA.Model.Request.AuthRequest;
import com.example.shop_LAVERA.Model.Response.AuthResponse;
import com.example.shop_LAVERA.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(@RequestBody AuthRequest request) {
        var result = authService.login(request);
        return ApiResponse.<AuthResponse>builder()
                .result(result)
                .build();
    }
}
