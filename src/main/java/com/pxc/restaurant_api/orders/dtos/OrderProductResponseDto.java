package com.pxc.restaurant_api.orders.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderProductResponseDto {
    private Long id;
    private String title;
    private Integer quantity;
    private BigDecimal price;
}
