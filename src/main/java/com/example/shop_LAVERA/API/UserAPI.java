package com.example.shop_LAVERA.API;


import com.example.shop_LAVERA.Model.ApiResponse;
import com.example.shop_LAVERA.Model.Request.createUserRequest;
import com.example.shop_LAVERA.Model.Response.UserResponse;
import com.example.shop_LAVERA.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserAPI {
    @Autowired
    private UserService userService;

    @PostMapping(value = "")
    public ApiResponse<UserResponse> createProduct(@RequestBody createUserRequest dto){
        ApiResponse<UserResponse> apiResponse = new ApiResponse<>();
        UserResponse msg = userService.createUser(dto);
        apiResponse.setResult(msg);
        return apiResponse;
    }
}
