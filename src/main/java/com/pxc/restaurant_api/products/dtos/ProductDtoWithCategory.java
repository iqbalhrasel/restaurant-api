package com.pxc.restaurant_api.products.dtos;

import com.pxc.restaurant_api.categories.CategoryDto;
import com.pxc.restaurant_api.products.AvailableStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductDtoWithCategory {
    private Integer id;
    private String title;
    private String description;
    private AvailableStatus status;
    private Integer quantity;
    private BigDecimal price;
    private String imageName;
    private boolean enabled;
    private CategoryDto category;
}
