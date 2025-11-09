package com.example.shop_LAVERA.API;


import com.example.shop_LAVERA.Model.ApiResponse;
import com.example.shop_LAVERA.Model.Request.createProductRequest;
import com.example.shop_LAVERA.Model.Request.updateProductRequest;
import com.example.shop_LAVERA.Model.Response.ProductsResponse;
import com.example.shop_LAVERA.Service.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductAPI {

    @Autowired
    private ProductsService productsService;

    @GetMapping("")
    public ApiResponse<List<ProductsResponse>> getProducts(@RequestParam Map<String, Object> params) {
        return ApiResponse.<List<ProductsResponse>>builder()
                .result(productsService.findALl(params))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductsResponse> findById(@PathVariable Long id) {
        return ApiResponse.<ProductsResponse>builder()
                .result(productsService.findById(id))
                .build();
    }

    @PostMapping(value = "", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<ProductsResponse> createProduct(@ModelAttribute createProductRequest dto){
        ApiResponse<ProductsResponse> apiResponse = new ApiResponse<>();
        ProductsResponse msg = productsService.create(dto);
        apiResponse.setResult(msg);
        return apiResponse;
    }

    @PatchMapping(value = "", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<ProductsResponse> updateProduct(@ModelAttribute updateProductRequest dto){
        ApiResponse<ProductsResponse> apiResponse = new ApiResponse<>();
        ProductsResponse msg = productsService.update(dto);
        apiResponse.setResult(msg);
        return apiResponse;
    }

    @DeleteMapping("")
    public ApiResponse<String> deleteProduct(@RequestParam List<Long> ids) {
        productsService.delete(ids);
        return ApiResponse.<String>builder()
                .result("Products has been deleted")
                .build();
    }
}
