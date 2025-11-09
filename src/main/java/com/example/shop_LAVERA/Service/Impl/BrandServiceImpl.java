package com.example.shop_LAVERA.Service.Impl;

import com.example.shop_LAVERA.Model.Response.BrandResponse;
import com.example.shop_LAVERA.Repository.BrandsRepository;
import com.example.shop_LAVERA.Repository.Entity.BrandsEntity;
import com.example.shop_LAVERA.Service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BrandServiceImpl implements BrandService {

    @Autowired
    private BrandsRepository brandsRepository;

    @Override
    public List<BrandResponse> findAll() {
        List<BrandsEntity> entities = brandsRepository.findAll();
        List<BrandResponse> responses = new ArrayList<>();
        for (BrandsEntity entity : entities) {
            BrandResponse brandResponse = new BrandResponse();
            brandResponse.setId(entity.getId());
            brandResponse.setTitle(entity.getTitle());
            brandResponse.setThumbnail(entity.getThumbnail());

            responses.add(brandResponse);
        }
        return responses;
    }
}
