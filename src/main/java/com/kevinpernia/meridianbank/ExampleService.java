package com.kevinpernia.meridianbank;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ExampleService {

    public ExampleRecord sayHello() {
        return new ExampleRecord("Hello from Spring Boot!", LocalDateTime.now());
    }
}
