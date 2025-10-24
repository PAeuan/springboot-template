package com.example.todoList.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Todo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column
    private boolean completed;

    @Column
    private LocalDate dueDate;

    public Todo() {
    }

    public Todo(String name, boolean completed, LocalDate dueDate) {

        this.name = name;
        this.completed = completed;
        this.dueDate = dueDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean getCompleted(){return completed; }

    public void setCompleted(boolean completed) {this.completed = completed;}

    public LocalDate getDueDate(){return dueDate;}

    public void setDueDate(LocalDate dueDate){this.dueDate = dueDate;}
}
