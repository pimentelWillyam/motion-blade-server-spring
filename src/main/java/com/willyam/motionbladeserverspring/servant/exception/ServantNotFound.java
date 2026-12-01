package com.willyam.motionbladeserverspring.servant.exception;

public class ServantNotFound extends RuntimeException {
    public ServantNotFound(String message) {
        super(message);
    }
}
