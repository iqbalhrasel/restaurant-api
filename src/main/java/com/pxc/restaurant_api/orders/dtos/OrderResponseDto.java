package com.pxc.restaurant_api.orders.dtos;

import com.pxc.restaurant_api.orders.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDto {
    private Long orderId;
    private String name;
    private String phone;
    private String deliveryLocation;
    private String address;
    private BigDecimal discount;
    private OrderStatus orderStatus;
    private LocalDateTime createdAt;
    private BigDecimal delivery;
    private List<OrderProductResponseDto> orderProducts;
}