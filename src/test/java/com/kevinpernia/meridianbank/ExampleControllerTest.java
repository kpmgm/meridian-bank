package com.kevinpernia.meridianbank;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDateTime;

@WebMvcTest(ExampleController.class)
public class ExampleControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private ExampleService exampleService;

    @Test
    void testController () throws Exception {
        // 1. Arrange
        Mockito.when(exampleService.sayHello()).thenReturn(new ExampleRecord("Hello!", LocalDateTime.now()));

        // 2. Act & Assert (chained after .perform)
        mockMvc.perform(MockMvcRequestBuilders.get("/api/example"))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("$.message")
                        .value("Hello!"));
    }
}
