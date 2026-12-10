package com.kevinpernia.meridianbank;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/example")
@Tag(name = "Example", description = "This is the example controller response")
public class ExampleController {

    @GetMapping
    @Operation(summary = "Returns an example string.")
    public ExampleRecord sayHello() {
        return new ExampleRecord("Hello from Spring Boot!", LocalDateTime.now());
    }
}
