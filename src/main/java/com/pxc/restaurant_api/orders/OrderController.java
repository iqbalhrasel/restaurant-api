package com.pxc.restaurant_api.orders;

import com.pxc.restaurant_api.commons.ErrorDto;
import com.pxc.restaurant_api.orders.dtos.*;
import com.pxc.restaurant_api.products.InsufficientProductQuantityException;
import com.pxc.restaurant_api.products.ProductNotFoundException;
import com.pxc.restaurant_api.users.UserNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.*;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/admin/today")
    public ResponseEntity<?> getOrdersToday(){
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Dhaka"));
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        List<OrderResponseDto> dto = orderService.getOrdersByDates(startOfDay, endOfDay);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/kitchen/today")
    public ResponseEntity<?> getKitchenOrdersToday(){
        LocalDate today = LocalDate.now(ZoneId.of("Asia/Dhaka"));
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        List<OrderResponseDto> dto = orderService.getKitchenOrdersByDates(startOfDay, endOfDay);
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/kitchen/{orderId}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable(name = "orderId") Long orderId,
                                               @Valid @RequestBody OrderUpdateStatusRequest request){
        orderService.updateOrderStatus(orderId, request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/admin/range")
    public ResponseEntity<?> getOrdersByDates(@Valid @RequestBody OrdersByDatesRequest request){
        LocalDate start = request.getStart();
        LocalDateTime startDate = start.atStartOfDay();

        LocalDate end = request.getEnd();
        LocalDateTime endDate = end.atTime(LocalTime.MAX);

        List<OrderResponseDto> dto = orderService.getOrdersByDates(startDate, endDate);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable(name = "id") Long id){
        var dto = orderService.getOrderById(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/check")
    public ResponseEntity<OrderStatusDto> checkOrder(@RequestBody @Valid OrderStatusRequest request){
        var dto = orderService.checkOrder(request);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/guest")
    public ResponseEntity<?> createOrder(@RequestBody @Valid CreateOrderRequest request){
        Long id = orderService.createOrder(request);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @PostMapping("/user")
    public ResponseEntity<?> createOrderUser(@RequestBody @Valid CreateOrderUserRequest request){
        Long id = orderService.createOrderUser(request);
        return ResponseEntity.ok(Map.of("id", id));
    }

    @DeleteMapping("/admin/{id}") //s
    public ResponseEntity<Void> cancelOrder(@PathVariable(name = "id") Long id){
        orderService.cancelOrder(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}")
    public ResponseEntity<Void> approveOrder(@PathVariable(name = "id") Long id){
        orderService.approveOrder(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/admin/{id}/modify")
    public ResponseEntity<?> modifyOrderUnprocessed(@PathVariable(name = "id") Long id,
                                                     @Valid @RequestBody ModifyOrderRequest request){
        var dtos = orderService.modifyOrderUnprocessed(id, request);
        return ResponseEntity.ok(dtos);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDto> handleProductNotFound(Exception e){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto(e.getMessage()));
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorDto> handleOrderNotFound(){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorDto("Order not found"));
    }

    @ExceptionHandler(InsufficientProductQuantityException.class)
    public ResponseEntity<ErrorDto> handleInsufficientProductQty(Exception e){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorDto(e.getMessage()));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDto> handleUserNotFound(){
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorDto("user not found"));
    }
}
