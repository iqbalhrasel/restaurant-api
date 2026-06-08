package com.pxc.restaurant_api.products.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Data
public class ProductUpdateImgRequest {
    @NotNull(message = "Image is required")
    private MultipartFile image;
}
