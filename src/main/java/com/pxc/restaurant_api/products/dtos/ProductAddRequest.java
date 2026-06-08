package com.pxc.restaurant_api.products.dtos;

import jakarta.validation.constraints.*;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Data
public class ProductAddRequest {
    @NotNull
    @Positive
    private Integer categoryId;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must be less than 255 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 255, message = "Description must be less than 255 characters")
    private String description;

    @NotNull(message = "Quantity required")
    @PositiveOrZero(message = "Can't be negative")
    private Integer quantity;

    @NotNull(message = "Quantity required")
    @Positive(message = "Price can't be zero or negative")
    private BigDecimal price;

    @NotNull(message = "Image is required")
    private MultipartFile image;
}
