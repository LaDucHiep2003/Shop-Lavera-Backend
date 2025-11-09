package com.example.shop_LAVERA.Repository.Custom.Impl;

import com.example.shop_LAVERA.Builder.ProductSearchBuilder;
import com.example.shop_LAVERA.Repository.Custom.ProductRepositoryCustom;
import com.example.shop_LAVERA.Repository.Entity.ProductsEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;

import java.lang.reflect.Field;
import java.util.List;

public class ProductRepositoryCustomImpl implements ProductRepositoryCustom {

    @PersistenceContext
    private EntityManager entityManager;

//    public static  void joinTable(ProductSearchBuilder productSearchBuilder, StringBuilder sql) {
//        Long brandId = productSearchBuilder.getBrandId();
//        if(brandId != null) {
//            sql.append(" inner join tour_category_mapping on t.id = tour_category_mapping.tour_id ");
//        }
//    }

    public static void queryNormal(ProductSearchBuilder productSearchBuilder, StringBuilder where) {
        try{
            Field[] fields = ProductSearchBuilder.class.getDeclaredFields();
            for(Field item : fields) {
                item.setAccessible(true);
                String fieldName = item.getName();
                if(!fieldName.equals("departure_date") && !fieldName.equals("end_date")){
                    Object value = item.get(productSearchBuilder);
                    if(value != null){
                        if(item.getType().getName().equals("java.lang.Long") || item.getType().getName().equals("java.lang.Integer")){
                            where.append(" And p." + fieldName + " = " + value + " ");
                        } else if (item.getType().getName().equals("java.lang.String")) {
                            where.append(" AND p." + fieldName + " Like '%" + value + "%' ");
                        }
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @Override
    public List<ProductsEntity> findAll(ProductSearchBuilder searchBuilder) {
        StringBuilder sql = new StringBuilder("Select p.* from products p ");
        StringBuilder where = new StringBuilder("Where deleted = false ");
        queryNormal(searchBuilder, where);
        sql.append(where);
        Query query = entityManager.createNativeQuery(sql.toString(), ProductsEntity.class);

        return query.getResultList();
    }

    @Override
    public void delete(List<Long> ids) {
        for(Long id : ids){
            ProductsEntity existingEntity = entityManager.find(ProductsEntity.class, id);
            if(existingEntity != null){
                existingEntity.setDeleted(true);
            }
        }
    }
}
