package com.pxc.restaurant_api.orders.dtos;

import com.pxc.restaurant_api.orders.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderUpdateStatusRequest {
    @NotNull(message = "Status is required")
    private OrderStatus orderStatus;
}
