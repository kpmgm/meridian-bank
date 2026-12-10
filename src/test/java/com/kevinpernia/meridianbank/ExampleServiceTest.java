package com.kevinpernia.meridianbank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ExampleServiceTest {

    @Test
    void sayHelloReturnsExpectedGreeting() {
        // 1. Arrange
        ExampleService exampleService = new ExampleService();

        // 2. Act
        ExampleRecord exampleRecord = exampleService.sayHello();

        // 3. Assert
        assertEquals("Hello from Spring Boot!", exampleRecord.message());
        assertNotNull(exampleRecord.timestamp());
    }
}
