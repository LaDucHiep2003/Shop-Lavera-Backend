package com.example.shop_LAVERA.Converter;

import com.example.shop_LAVERA.Model.Response.ProductsResponse;
import com.example.shop_LAVERA.Repository.Entity.ProductsEntity;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductDTOConverter {

    @Autowired
    private ModelMapper modelMapper;

    public ProductsResponse toProductDTO(ProductsEntity item){
        return modelMapper.map(item, ProductsResponse.class);
    }

}
