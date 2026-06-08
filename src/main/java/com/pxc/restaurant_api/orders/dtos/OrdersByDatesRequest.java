package com.pxc.restaurant_api.orders.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class OrdersByDatesRequest {
    @NotNull(message = "must provide start date")
    private LocalDate start;

    @NotNull(message = "must provide end date")
    private LocalDate end;
}
