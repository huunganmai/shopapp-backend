package com.huungan.shopapp.exceptions;

public class RevokedTokenException extends Exception{
    public RevokedTokenException(String message) {
        super(message);
    }
}
