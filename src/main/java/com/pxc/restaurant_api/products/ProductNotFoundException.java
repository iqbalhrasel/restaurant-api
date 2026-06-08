package com.pxc.restaurant_api.products;

public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException(){}
    public ProductNotFoundException(String message){
        super(message);
    }
}
