package com.example.shop_LAVERA.Service.Impl;


import com.example.shop_LAVERA.Builder.ProductSearchBuilder;
import com.example.shop_LAVERA.Converter.ProductDTOConverter;
import com.example.shop_LAVERA.Converter.ProductSearchBuilderConverter;
import com.example.shop_LAVERA.Model.Request.createProductRequest;
import com.example.shop_LAVERA.Model.Request.updateProductRequest;
import com.example.shop_LAVERA.Model.Response.ProductsResponse;
import com.example.shop_LAVERA.Repository.BrandsRepository;
import com.example.shop_LAVERA.Repository.Entity.ProductsEntity;
import com.example.shop_LAVERA.Repository.ProductsRepository;
import com.example.shop_LAVERA.Service.CloudinaryService;
import com.example.shop_LAVERA.Service.ProductsService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Transactional
public class ProductServiceImpl implements ProductsService {
    @Autowired
    private ProductsRepository productsRepository;

    @Autowired
    private ProductDTOConverter productDTOConverter;

    @Autowired
    private ProductSearchBuilderConverter productSearchBuilderConverter;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private BrandsRepository brandsRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    @Override
    public List<ProductsResponse> findALl(Map<String, Object> params) {
        ProductSearchBuilder productSearchBuilder = productSearchBuilderConverter.toProductSearchBuilder(params);
        List<ProductsEntity> productsEntities = productsRepository.findAll(productSearchBuilder);
        List<ProductsResponse> result = new ArrayList<>();
        for (ProductsEntity productsEntity : productsEntities) {

            ProductsResponse productsResponse = new ProductsResponse();
            productsResponse.setId(productsEntity.getId());
            productsResponse.setDiscount(productsEntity.getDiscount());
            productsResponse.setOrigin(productsEntity.getOrigin());
            productsResponse.setThumbnail(productsEntity.getThumbnail());
            productsResponse.setTitle(productsEntity.getTitle());
            productsResponse.setQuantity(productsEntity.getQuantity());
            productsResponse.setPrice(productsEntity.getPrice());
            productsResponse.setBrandId(productsEntity.getBrandId());
            productsResponse.setNewPrice(productsEntity.getPrice() - (productsEntity.getPrice() * productsEntity.getDiscount() / 100) );

            result.add(productsResponse);
        }
        return result;
    }

    @Override
    public ProductsResponse findById(Long id) {
        ProductsEntity productsEntity = productsRepository.findById(id).get();
        ProductsResponse productsResponse = productDTOConverter.toProductDTO(productsEntity);
        productsResponse.setNewPrice(productsEntity.getPrice() - (productsEntity.getPrice() * productsEntity.getDiscount() / 100) );
        productsResponse.setPrice(productsEntity.getPrice());

        return productsResponse;
    }

    @Override
    public ProductsResponse create(createProductRequest dto) {
        ProductsEntity productsEntity = new ProductsEntity();

        productsEntity.setTitle(dto.getTitle());
        productsEntity.setPrice(dto.getPrice());
        productsEntity.setQuantity(dto.getQuantity());
        productsEntity.setDiscount(dto.getDiscount());
        productsEntity.setOrigin(dto.getOrigin());
        if (dto.getThumbnail() != null && !dto.getThumbnail().isEmpty()) {
            String imageUrl = cloudinaryService.uploadFile(dto.getThumbnail());
            productsEntity.setThumbnail(imageUrl);
        }
        productsEntity.setCreated_at(new Date());
        productsEntity.setBrandId(dto.getBrandId());
        productsEntity.setDeleted(false);
        productsRepository.save(productsEntity);


        ProductsResponse result = new ProductsResponse();
        result.setId(productsEntity.getId());
        result.setDiscount(productsEntity.getDiscount());
        result.setOrigin(productsEntity.getOrigin());
        result.setThumbnail(productsEntity.getThumbnail());
        result.setTitle(productsEntity.getTitle());
        result.setQuantity(productsEntity.getQuantity());
        result.setPrice(productsEntity.getPrice());
        result.setNewPrice(productsEntity.getPrice() - (productsEntity.getPrice() * productsEntity.getDiscount() / 100) );

        return result;
    }

    @Override
    public ProductsResponse update(updateProductRequest dto) {
        ProductsEntity productsEntity = productsRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + dto.getId()));

        String oldImageUrl = productsEntity.getThumbnail();

        // Update các field
        if (dto.getTitle() != null) {
            productsEntity.setTitle(dto.getTitle());
        }
        if (dto.getPrice() != null) {
            productsEntity.setPrice(dto.getPrice());
        }
        if (dto.getQuantity() != null) {
            productsEntity.setQuantity(dto.getQuantity());
        }
        if (dto.getDiscount() != null) {
            productsEntity.setDiscount(dto.getDiscount());
        }
        if (dto.getOrigin() != null) {
            productsEntity.setOrigin(dto.getOrigin());
        }
        if (dto.getBrandId() != null) {
            productsEntity.setBrandId(dto.getBrandId());
        }

        // Upload ảnh mới nếu có
        if (dto.getThumbnail() != null && !dto.getThumbnail().isEmpty()) {
            String newImageUrl = cloudinaryService.uploadFile(dto.getThumbnail());
            productsEntity.setThumbnail(newImageUrl);

            if (oldImageUrl != null && !oldImageUrl.isEmpty()) {
                try {
                    String publicId = cloudinaryService.extractPublicId(oldImageUrl);
                    if (publicId != null) {
                        cloudinaryService.deleteFile("products/" + publicId);
                    }
                } catch (Exception e) {
                    // Log error nhưng không fail request
                    System.err.println("Failed to delete old image: " + e.getMessage());
                }
            }
        }

        productsRepository.save(productsEntity);

        ProductsResponse result = new ProductsResponse();
        modelMapper.map(productsEntity, result);
        result.setPrice(productsEntity.getPrice());
        result.setNewPrice(productsEntity.getPrice() - (productsEntity.getPrice() * productsEntity.getDiscount() / 100));

        return result;
    }

    @Override
    public void delete(List<Long> ids) {
        productsRepository.delete(ids);
    }
}
