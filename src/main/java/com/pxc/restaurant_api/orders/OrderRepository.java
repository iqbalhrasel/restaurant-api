package com.pxc.restaurant_api.orders;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @EntityGraph(attributePaths = "orderProducts.product")
    @Query("SELECT o FROM Order o WHERE o.createdAt>:start AND o.createdAt<:end")
    List<Order> getOrdersOfDays(@Param("start") LocalDateTime start,
                                @Param("end") LocalDateTime end);

    @EntityGraph(attributePaths = "orderProducts.product")
    @Query("""
            SELECT o FROM Order o
            WHERE o.createdAt>:start
            AND o.createdAt<:end
            AND (o.orderStatus='ORDER_APPROVED' OR o.orderStatus='ORDER_PREPARING')
          """)
    List<Order> getKitchenOrdersOfDays(@Param("start") LocalDateTime start,
                                @Param("end") LocalDateTime end);

    @Query("SELECT o.orderStatus as orderStatus, o.name as name FROM Order o WHERE o.id=:orderId and o.phone=:phone")
    Optional<OrderCheckProjection> getOrderStatus(@Param("orderId") Long orderId,
                                         @Param("phone") String phone);

    @EntityGraph(attributePaths = "orderProducts.product")
    @Query("SELECT o FROM Order o WHERE o.id=:id")
    Optional<Order> getOrderById(@Param("id") Long id);
}
