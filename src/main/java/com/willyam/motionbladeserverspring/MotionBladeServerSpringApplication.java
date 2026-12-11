package com.willyam.motionbladeserverspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

import java.util.Arrays;

@SpringBootApplication
public class MotionBladeServerSpringApplication {

    public static void main(String[] args) {

        SpringApplication.run(MotionBladeServerSpringApplication.class, args);

     System.out.println("args: " + Arrays.toString(args));
    }


}
