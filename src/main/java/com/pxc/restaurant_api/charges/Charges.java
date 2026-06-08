package com.pxc.restaurant_api.charges;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "charges")
public class Charges {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "discount")
    private BigDecimal discount;

    @Column(name = "delivery")
    private BigDecimal delivery;
}
