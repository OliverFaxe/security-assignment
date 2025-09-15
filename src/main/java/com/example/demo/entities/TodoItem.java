package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "todo_item")
public class TodoItem {

    public TodoItem() {
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "todo_item_id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY) // många todos hör till en lista
    @JoinColumn(name = "todo_list_id", nullable = false) // Foreign key
    private TodoList todoList;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @PrePersist
    public void setDefaultDueDate() { // Körs ifall dueDate inte sätts manuellt
        if (this.dueDate == null) {
            this.dueDate = LocalDate.now().plusWeeks(2);
        }
    }

    @Column(name = "done", nullable = false)
    private boolean done = false;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public TodoList getTodoList() {
        return todoList;
    }

    public void setTodoList(TodoList todoList) {
        this.todoList = todoList;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
