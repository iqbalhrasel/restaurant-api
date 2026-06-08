package com.pxc.restaurant_api.orders.dtos;

import com.pxc.restaurant_api.orders.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderStatusDto {
    private OrderStatus orderStatus;
    private String name;
}
