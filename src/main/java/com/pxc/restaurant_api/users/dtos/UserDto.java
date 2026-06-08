package com.pxc.restaurant_api.users.dtos;

import lombok.Data;

@Data
public class UserDto {
    private String name;
    private String phone;
    private String deliveryLocation;
    private String address;
}
