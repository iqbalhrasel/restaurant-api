package com.pxc.restaurant_api.products;

public class InsufficientProductQuantityException extends RuntimeException{
    public InsufficientProductQuantityException(){
        super("Insufficient product quantity");
    }
    public InsufficientProductQuantityException(String message){
        super(message);
    }
}
