package com.example.shop_LAVERA.Repository.Custom;

import com.example.shop_LAVERA.Builder.ProductSearchBuilder;
import com.example.shop_LAVERA.Repository.Entity.ProductsEntity;

import java.util.List;

public interface ProductRepositoryCustom {
    List<ProductsEntity> findAll(ProductSearchBuilder searchBuilder);
    void delete(List<Long> ids);
}
