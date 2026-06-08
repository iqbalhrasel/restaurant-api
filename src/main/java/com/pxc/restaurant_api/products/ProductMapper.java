package com.pxc.restaurant_api.products;

import com.pxc.restaurant_api.categories.CategoryDto;
import com.pxc.restaurant_api.products.dtos.ProductAddRequest;
import com.pxc.restaurant_api.products.dtos.ProductDto;
import com.pxc.restaurant_api.products.dtos.ProductDtoWithCategory;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDtoWithCategory toDtoWithCategory(Product product) {
        if(product == null)
            return null;

        var dto = new ProductDtoWithCategory();
        dto.setId(product.getId());
        dto.setTitle(product.getTitle());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setStatus(product.getStatus());
        dto.setImageName(product.getImageName());
        dto.setEnabled(product.isEnabled());

        dto.setCategory(new CategoryDto(product.getCategory().getId(), product.getCategory().getName()));

        return dto;
    }

    public Product toEntity(ProductAddRequest request){
        if(request == null)
            return null;

        var product = new Product();
        product.setTitle(request.getTitle());
        product.setDescription(request.getDescription());
        product.setQuantity(request.getQuantity());
        product.setPrice(request.getPrice());

        return product;
    }
}
