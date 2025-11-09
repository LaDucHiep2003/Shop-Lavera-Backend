package com.example.shop_LAVERA.Repository;

import com.example.shop_LAVERA.Repository.Custom.ProductRepositoryCustom;
import com.example.shop_LAVERA.Repository.Entity.ProductsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<ProductsEntity, Long>, ProductRepositoryCustom {
}
