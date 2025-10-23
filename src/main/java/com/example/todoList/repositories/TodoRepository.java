package com.example.todoList.repositories;

import com.example.todoList.entities.Todo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;

import java.util.List;

public interface TodoRepository extends CrudRepository<Todo, Long> {
    @NonNull
    public List<Todo> findAll();
}
