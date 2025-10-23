package com.example.todoList.service;

import com.example.todoList.entities.Todo;
import com.example.todoList.models.request.NewTodoRequest;
import com.example.todoList.repositories.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getTodos() {
        return todoRepository.findAll();
    }

    public void addTodo(NewTodoRequest newTodoRequest) {
        Todo todo = new Todo(newTodoRequest.getName());
        todoRepository.save(todo);
    }
}
