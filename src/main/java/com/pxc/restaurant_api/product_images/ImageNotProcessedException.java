package com.pxc.restaurant_api.product_images;

public class ImageNotProcessedException extends RuntimeException{
    public ImageNotProcessedException(String message){
        super(message);
    }
}
