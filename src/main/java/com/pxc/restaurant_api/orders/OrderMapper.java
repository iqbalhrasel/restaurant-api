package com.pxc.restaurant_api.orders;

import com.pxc.restaurant_api.orders.dtos.OrderProductResponseDto;
import com.pxc.restaurant_api.orders.dtos.OrderResponseDto;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {
    public OrderResponseDto toOrderResponseDto(Order order, boolean isDateStored){
        var dto = new OrderResponseDto();
        dto.setName(order.getName());
        dto.setOrderId(order.getId());
        dto.setPhone(order.getPhone());
        dto.setAddress(order.getAddress());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setDeliveryLocation(order.getDeliveryLocation());
        dto.setDelivery(order.getDeliveryCharge());

        dto.setCreatedAt(order.getCreatedAt());

        var discountAmount = order.getOrderProducts().getFirst().getDiscount();
        dto.setDiscount(discountAmount);
        dto.setOrderProducts(
                order
                        .getOrderProducts()
                        .stream()
                        .map(op-> new OrderProductResponseDto(
                                op.getId(),
                                op.getProduct().getTitle(),
                                op.getQuantity(),
                                op.getPrice()
                                )
                        )
                        .toList()
        );

        return dto;
    }
}
