package com.example.shop_LAVERA.API;


import com.example.shop_LAVERA.Model.ApiResponse;
import com.example.shop_LAVERA.Model.Response.BrandResponse;
import com.example.shop_LAVERA.Service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@CrossOrigin
public class BrandAPI {
    @Autowired
    private BrandService brandService;

    @GetMapping("")
    public ApiResponse<List<BrandResponse>> getBrands() {
        return ApiResponse.<List<BrandResponse>>builder()
                .result(brandService.findAll())
                .build();
    }
}
