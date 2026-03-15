package com.odero.userapplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SpringBootApplication
public class UserApplication {

    public static void main(String[] args) {
     //embedded Tomcat runs automatically
        SpringApplication.run(UserApplication.class, args);
    }

}
