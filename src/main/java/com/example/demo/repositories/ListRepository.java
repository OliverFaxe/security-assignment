package com.example.demo.repositories;

import com.example.demo.entities.TodoList;
import com.example.demo.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ListRepository extends JpaRepository<TodoList, Integer> {

    // Fetch all lists belonging to a specific user
    List<TodoList> findByUser(User user);

    Optional<TodoList> findByIdAndUser(Integer id, User user);

    Optional<TodoList> findByTitle(String title); // keep if needed
}

