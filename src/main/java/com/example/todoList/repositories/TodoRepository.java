package com.example.todoList.repositories;

import com.example.todoList.entities.Todo;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;
import org.yaml.snakeyaml.events.Event;

import java.util.List;
import java.util.Optional;

public interface TodoRepository extends CrudRepository<Todo, Long> {
    @NonNull
    public List<Todo> findAll();

    Optional<Todo> findById(Long id);

}
