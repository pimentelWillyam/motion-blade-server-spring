package com.willyam.motionbladeserverspring.servant.exception;

public class ServantAlreadyExists extends RuntimeException {
    public ServantAlreadyExists(String message) {
        super(message);
    }
}
