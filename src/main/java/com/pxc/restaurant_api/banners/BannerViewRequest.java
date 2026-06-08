package com.pxc.restaurant_api.banners;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BannerViewRequest {
    @NotNull(message = "Enabled required")
    private Boolean enabled;
}
