package com.pxc.restaurant_api.charges;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ChargesDto {
    private BigDecimal discountAmount;
    private BigDecimal delivery;
}
