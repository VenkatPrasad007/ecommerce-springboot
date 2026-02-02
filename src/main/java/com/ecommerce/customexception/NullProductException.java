package com.ecommerce.customexception;

public class NullProductException extends RuntimeException{

    public NullProductException(String string) {
        super(string);
    }

}
