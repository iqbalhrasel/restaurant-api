package com.pxc.restaurant_api.locations;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LocationAddRequest {
    @NotBlank(message = "Location is required")
    private String name;
}
