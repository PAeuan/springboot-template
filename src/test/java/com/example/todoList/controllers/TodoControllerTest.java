package com.example.todoList.controllers;

import com.example.todoList.service.TodoService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(MockitoExtension.class)
public class TodoControllerTest {

    @Mock
    private TodoService todoService;

    private TodoController todoController;

    private MockMvc mockMvc;

    @BeforeEach
    void setup() {
        todoController = new TodoController(todoService);
        mockMvc = MockMvcBuilders.standaloneSetup(todoController).build();
    }

    @Test
    void testHelloWorldEndpointReturnsHelloWorld() throws Exception{
        // Given
        // Normally would define mocks here

        // When
        MvcResult response = mockMvc.perform(get("/todo/helloWorld")).andReturn();

        // Assert
        assertEquals("Hello World", response.getResponse().getContentAsString());
        assertEquals(200, response.getResponse().getStatus());
    }
}
