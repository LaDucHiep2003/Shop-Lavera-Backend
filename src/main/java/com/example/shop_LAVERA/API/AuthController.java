package com.example.shop_LAVERA.API;

import com.example.shop_LAVERA.Model.ApiResponse;
import com.example.shop_LAVERA.Model.Request.AuthRequest;
import com.example.shop_LAVERA.Model.Request.IntrospectRequest;
import com.example.shop_LAVERA.Model.Response.AuthResponse;
import com.example.shop_LAVERA.Model.Response.IntrospectResponse;
import com.example.shop_LAVERA.Service.AuthService;
import com.nimbusds.jose.JOSEException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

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

    @PostMapping("/introspect")
    public ApiResponse<IntrospectResponse> authenticate(@RequestBody IntrospectRequest request)
            throws ParseException, JOSEException {
        var result = authService.introspect(request);
        return ApiResponse.<IntrospectResponse>builder()
                .result(result)
                .build();
    }
}
