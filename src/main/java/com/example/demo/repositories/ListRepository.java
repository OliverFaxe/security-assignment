package com.example.demo.repositories;

import com.example.demo.entities.TodoList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ListRepository extends JpaRepository<TodoList, Long> {

    Optional<TodoList> findByTitle(String title);

}
