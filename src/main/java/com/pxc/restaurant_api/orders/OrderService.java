package com.pxc.restaurant_api.orders;

import com.pxc.restaurant_api.auth.AuthService;
import com.pxc.restaurant_api.charges.ChargesRepository;
import com.pxc.restaurant_api.order_notification.NotificationService;
import com.pxc.restaurant_api.orders.dtos.*;
import com.pxc.restaurant_api.products.AvailableStatus;
import com.pxc.restaurant_api.products.InsufficientProductQuantityException;
import com.pxc.restaurant_api.products.ProductNotFoundException;
import com.pxc.restaurant_api.products.ProductRepository;
import com.pxc.restaurant_api.users.UserNotFoundException;
import com.pxc.restaurant_api.users.UserRole;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@AllArgsConstructor
@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderProductRepository orderProductRepository;
    private final ChargesRepository chargesRepository;
    private final NotificationService notificationService;
    private final OrderMapper orderMapper;
    private final AuthService authService;

    public Long createOrder(CreateOrderRequest request) {
        var charges = chargesRepository.findAll().getFirst();

        var productIds = request
                .getOrderItems()
                .stream()
                .map(oi -> oi.getProductId())
                .toList();

        var products = productRepository.findAllById(productIds);

        if (productIds.size() != products.size())
            throw new ProductNotFoundException("One or more products not found");

        var order = new Order();
        order.setOrderStatus(OrderStatus.ORDER_PLACED);
        order.setName(request.getName());
        order.setDeliveryLocation(request.getDeliveryLocation());
        order.setAddress(request.getAddress());
        order.setPhone(request.getPhone());
        order.setCreatedAt(LocalDateTime.now(ZoneId.of("Asia/Dhaka")));
        order.setDeliveryCharge(charges.getDelivery());

        List<OrderProduct> orderProductList = new ArrayList<>();
        for (var product : products){
            var item = request
                    .getOrderItems()
                    .stream()
                    .filter(oi -> oi.getProductId().equals(product.getId()))
                    .findFirst()
                    .get();

            var orderProduct = new OrderProduct();
            orderProduct.setDiscount(charges.getDiscount());
            orderProduct.setQuantity(item.getQuantity());
            orderProduct.setPrice(product.getPrice());
            orderProduct.setProduct(product);
            orderProduct.setOrder(order);

            orderProductList.add(orderProduct);
        }
        order.setOrderProducts(orderProductList);

        orderRepository.save(order);

        //send note to owner via websocket
        notificationService.notifyNewOrder(order);
        return order.getId();
    }

    public Long createOrderUser(CreateOrderUserRequest request) {
        var user = authService.getCurrentUser();
        if(user == null)
            throw new UserNotFoundException();

        var charges = chargesRepository.findAll().getFirst();

        var productIds = request
                .getOrderItems()
                .stream()
                .map(oi -> oi.getProductId())
                .toList();

        var products = productRepository.findAllById(productIds);

        if (productIds.size() != products.size())
            throw new ProductNotFoundException("One or more products not found");

        var order = new Order();
        order.setOrderStatus(OrderStatus.ORDER_PLACED);
        order.setName(user.getName());

        if(user.getUserRole() == UserRole.STAFF){
            order.setDeliveryLocation("Staff");
            order.setAddress("Staff");
        }else {
            order.setDeliveryLocation(user.getDeliveryLocation());
            order.setAddress(user.getAddress());
        }
        order.setPhone(user.getPhone());
        order.setCreatedAt(LocalDateTime.now(ZoneId.of("Asia/Dhaka")));
        order.setDeliveryCharge(charges.getDelivery());
        order.setUser(user);

        List<OrderProduct> orderProductList = new ArrayList<>();
        for (var product : products){
            var item = request
                    .getOrderItems()
                    .stream()
                    .filter(oi -> oi.getProductId().equals(product.getId()))
                    .findFirst()
                    .get();

            var orderProduct = new OrderProduct();
            orderProduct.setDiscount(charges.getDiscount());
            orderProduct.setQuantity(item.getQuantity());
            orderProduct.setPrice(product.getPrice());
            orderProduct.setProduct(product);
            orderProduct.setOrder(order);

            orderProductList.add(orderProduct);
        }
        order.setOrderProducts(orderProductList);

        orderRepository.save(order);

        //send note to owner via websocket
        notificationService.notifyNewOrder(order);
        return order.getId();
    }

    public List<OrderResponseDto> getOrdersByDates(LocalDateTime startOfDay, LocalDateTime endOfDay) {
        var orders = orderRepository.getOrdersOfDays(startOfDay, endOfDay);
        orders.sort(Comparator.comparing(Order::getId).reversed());

        return orders
                .stream()
                .map(order -> orderMapper.toOrderResponseDto(order, true))
                .toList();
    }

    public List<OrderResponseDto> getKitchenOrdersByDates(LocalDateTime startOfDay, LocalDateTime endOfDay) {
        var orders = orderRepository.getKitchenOrdersOfDays(startOfDay, endOfDay);
        orders.sort(Comparator.comparing(Order::getId).reversed());

        return orders
                .stream()
                .map(order -> orderMapper.toOrderResponseDto(order, true))
                .toList();
    }

    public OrderStatusDto checkOrder(OrderStatusRequest request) {
        var orderStatus = orderRepository
                .getOrderStatus(request.getOrderId(), request.getPhone())
                .orElseThrow(OrderNotFoundException::new);

        return new OrderStatusDto(orderStatus.getOrderStatus(), orderStatus.getName());
    }

    public void cancelOrder(Long id) {
        var order = orderRepository
                .findById(id)
                .orElseThrow(OrderNotFoundException::new);
        orderRepository.delete(order);
    }

    public void approveOrder(Long id) {
        var order = orderRepository
                .getOrderById(id)
                .orElseThrow(OrderNotFoundException::new);
        order.setOrderStatus(OrderStatus.ORDER_APPROVED);

        var products = order
                .getOrderProducts()
                .stream()
                .map(op -> op.getProduct())
                .toList();

        for(var prod : products){
            var orderProduct = order
                    .getOrderProducts()
                    .stream()
                    .filter(op -> op.getProduct().getId().equals(prod.getId()))
                    .findFirst()
                    .get();

            if(orderProduct.getQuantity() > prod.getQuantity())
                throw new InsufficientProductQuantityException();

            prod.setQuantity(prod.getQuantity() - orderProduct.getQuantity());
            if (prod.getQuantity() == 0)
                prod.setStatus(AvailableStatus.OUT_OF_STOCK);
        }

        orderRepository.save(order);
        productRepository.saveAll(products);

        // send msg to kitchen
        notificationService.notifyApprovedOrder(order);
    }


    public OrderResponseDto getOrderById(Long id) {
        var order = orderRepository
                .getOrderById(id)
                .orElseThrow(OrderNotFoundException::new);
        return orderMapper.toOrderResponseDto(order, true);
    }

    public List<OrderProductResponseDto> modifyOrderUnprocessed(Long id, ModifyOrderRequest request) {
        BigDecimal discountAmount = BigDecimal.ZERO;

        var order = orderRepository
                .getOrderById(id)
                .orElseThrow(OrderNotFoundException::new);

        order.getOrderProducts().removeIf(op -> {
            var opDto = request
                    .getOrderProducts()
                    .stream()
                    .filter(mop -> mop.getId().equals(op.getId()))
                    .findFirst()
                    .orElseThrow();
            return opDto.getQuantity() == 0;
        });

        for(var orderProduct : order.getOrderProducts()){
            var opDto = request
                    .getOrderProducts()
                    .stream()
                    .filter(mop -> mop.getId().equals(orderProduct.getId()))
                    .findFirst()
                    .get();
            orderProduct.setQuantity(opDto.getQuantity());

            if(discountAmount.equals(BigDecimal.ZERO))
                discountAmount = orderProduct.getDiscount();
        }

        orderRepository.save(order);

        //handle additional products
//        var charges = chargesRepository.findAll().getFirst();

        var productIds = request
                .getAdditionalProducts()
                .stream()
                .map(p -> p.getProductId())
                .toList();
        var products = productRepository.findAllById(productIds);
        if(productIds.size() != products.size())
            throw new ProductNotFoundException("One or more products not found");

        List<OrderProduct> newOrderProducts = new ArrayList<>();
        for(var ap : request.getAdditionalProducts()){
            var prod = products
                    .stream()
                    .filter(p -> p.getId().equals(ap.getProductId()))
                    .findFirst()
                    .orElseThrow();

            var orderProduct = new OrderProduct();
            orderProduct.setQuantity(ap.getQuantity());
            orderProduct.setDiscount(discountAmount);
            orderProduct.setPrice(prod.getPrice());
            orderProduct.setProduct(prod);
            orderProduct.setOrder(order);

            newOrderProducts.add(orderProduct);
        }
        orderProductRepository.saveAll(newOrderProducts);

        return newOrderProducts
                .stream()
                .map(op ->
                        new OrderProductResponseDto(
                                op.getId(),
                                op.getProduct().getTitle(),
                                op.getQuantity(),
                                op.getPrice()
                        )
                )
                .toList();
    }

    public void updateOrderStatus(Long orderId, @Valid OrderUpdateStatusRequest request) {
        var order = orderRepository
                .findById(orderId)
                .orElseThrow(OrderNotFoundException::new);
        order.setOrderStatus(request.getOrderStatus());
        orderRepository.save(order);
    }
}
