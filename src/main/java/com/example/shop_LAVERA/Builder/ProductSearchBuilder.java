package com.example.shop_LAVERA.Builder;

public class ProductSearchBuilder {
    private final Integer id;
    private final String title;
    private final Integer price;
    private final Long brand_id;

    public ProductSearchBuilder(Builder builder) {
        this.id = builder.id;
        this.title = builder.title;
        this.price = builder.price;
        this.brand_id = builder.brand_id;
    }

    public Integer getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Integer getPrice() {
        return price;
    }

    public Long getBrand_id() {
        return brand_id;
    }

    public static class Builder {

        private Integer id;
        private String title;
        private Integer price;
        private Long brand_id;

        public Builder setId(Integer id) {
            this.id = id;
            return this;
        }

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setPrice(Integer price) {
            this.price = price;
            return this;
        }

        public Builder setBrand_id(Long brand_id) {
            this.brand_id = brand_id;
            return this;
        }

        public ProductSearchBuilder build() {
            return new ProductSearchBuilder(this);
        }
    }
}
