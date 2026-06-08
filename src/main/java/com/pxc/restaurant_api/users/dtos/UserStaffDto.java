package com.pxc.restaurant_api.users.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserStaffDto {
    private Long id;
    private String name;
}
