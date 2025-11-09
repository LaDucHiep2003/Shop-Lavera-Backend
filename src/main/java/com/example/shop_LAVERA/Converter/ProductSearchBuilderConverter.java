package com.example.shop_LAVERA.Converter;


import com.example.shop_LAVERA.Builder.ProductSearchBuilder;
import com.example.shop_LAVERA.Utils.MapUtil;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ProductSearchBuilderConverter {
    public ProductSearchBuilder toProductSearchBuilder(Map<String, Object> params) {
        ProductSearchBuilder toProductSearchBuilder = new ProductSearchBuilder.Builder()
                .setId(MapUtil.getObject(params, "id", Integer.class))
                .setTitle(MapUtil.getObject(params, "title", String.class))
                .setPrice(MapUtil.getObject(params, "price", Integer.class))
                .setBrand_id(MapUtil.getObject(params, "brandId", Long.class))
                .build();
        return toProductSearchBuilder;
    }
}
