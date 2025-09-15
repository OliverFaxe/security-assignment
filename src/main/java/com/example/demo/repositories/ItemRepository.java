package com.example.demo.repositories;

import com.example.demo.entities.TodoItem;
import com.example.demo.entities.TodoList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<TodoItem, Integer> {

    // Find all TodoItems belonging to a specific TodoList
    List<TodoItem> findByTodoList(TodoList todoList);

}
