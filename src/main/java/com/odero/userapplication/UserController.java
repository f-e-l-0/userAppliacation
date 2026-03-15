package com.odero.userapplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/students")
public  class  UserController{
    private final List<String> students=List.of("Felix","john","mike","dan");
@GetMapping
    public List<String> getStudents() {
    //response in JSON
        return students;
    }
}
