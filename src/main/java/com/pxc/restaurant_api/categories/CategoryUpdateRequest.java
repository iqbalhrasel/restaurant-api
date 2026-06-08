package com.pxc.restaurant_api.categories;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryUpdateRequest {
    @NotBlank(message = "Category name required")
    @Size(max = 255, message = "Not more than 255 characters")
    private String name;
}
