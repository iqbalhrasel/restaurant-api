package com.pxc.restaurant_api.charges;

import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class DeliveryChargeUpdateRequest {
    @PositiveOrZero
    private BigDecimal deliveryCharge;
}
