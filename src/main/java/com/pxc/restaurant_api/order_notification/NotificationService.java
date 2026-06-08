package com.pxc.restaurant_api.order_notification;

import com.pxc.restaurant_api.orders.Order;
import com.pxc.restaurant_api.orders.OrderMapper;
import lombok.AllArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class NotificationService {
    private final SimpMessagingTemplate messagingTemplate;
    private final OrderMapper orderMapper;

    public void notifyNewOrder(Order order) {
        var dto = orderMapper.toOrderResponseDto(order, false);

        messagingTemplate.convertAndSend("/topic/orders", dto);
    }

    public void notifyApprovedOrder(Order order) {
        var dto = orderMapper.toOrderResponseDto(order, false);

        messagingTemplate.convertAndSend("/topic/kitchen", dto);
    }

}
