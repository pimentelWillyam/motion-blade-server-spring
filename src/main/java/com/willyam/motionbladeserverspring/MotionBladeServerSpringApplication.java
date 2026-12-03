package com.willyam.motionbladeserverspring;

import com.willyam.motionbladeserverspring.servant.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

@SpringBootApplication
public class MotionBladeServerSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(MotionBladeServerSpringApplication.class, args);
    }

}
