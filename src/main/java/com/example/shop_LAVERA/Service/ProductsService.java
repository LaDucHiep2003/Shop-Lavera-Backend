package com.example.shop_LAVERA.Service;


import com.example.shop_LAVERA.Model.Request.createProductRequest;
import com.example.shop_LAVERA.Model.Request.updateProductRequest;
import com.example.shop_LAVERA.Model.Response.ProductsResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

public interface ProductsService {

    List<ProductsResponse> findALl(Map<String, Object> params);
    ProductsResponse findById(Long id);
    ProductsResponse create(createProductRequest dto);
    ProductsResponse update(updateProductRequest dto);
    void delete(List<Long> ids);
}
