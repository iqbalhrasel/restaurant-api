package com.pxc.restaurant_api.banners;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BannerDto {
    private Integer id;
    private String title;
    private String imageName;
    private boolean enabled;
}
