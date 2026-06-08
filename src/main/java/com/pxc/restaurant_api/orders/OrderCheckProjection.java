package com.pxc.restaurant_api.orders;

public interface OrderCheckProjection {
    OrderStatus getOrderStatus();
    String getName();
}
