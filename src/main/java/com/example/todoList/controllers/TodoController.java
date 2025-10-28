package com.example.todoList.controllers;


import com.example.todoList.entities.Todo;
import com.example.todoList.exceptions.TodoIDNotFoundException;
import com.example.todoList.models.request.NewTodoRequest;
import com.example.todoList.service.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping("/helloWorld")
    public ResponseEntity<String> getHelloWorld() {
        return ResponseEntity.ok("Hello World");
    }

    @GetMapping("getAll")
    public ResponseEntity<List<Todo>> getAll() {
        return ResponseEntity.ok(todoService.getTodos());
    }

    @PostMapping("new")
    public ResponseEntity<Void> newTodo(@Validated @RequestBody NewTodoRequest newTodoRequest) {
            todoService.addTodo(newTodoRequest);
            return ResponseEntity.ok().build();
    }

    @PatchMapping("{todoID}/setComplete")
    public ResponseEntity<Void> patchComplete(@PathVariable("todoID") Long id){

            System.out.println(id);//TODO REMOVE THIS
            todoService.updateTodoCompleted(id);
            return ResponseEntity.accepted().build();
    }



}
