package com.example.demo.controllers;

import com.example.demo.entities.TodoItem;
import com.example.demo.repositories.ItemRepository;
import com.example.demo.repositories.ListRepository;
import com.example.demo.repositories.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
@RequestMapping("/items")
public class ItemController {

    ItemRepository itemRepository;
    ListRepository listRepository;
    UserRepository userRepository;

    public ItemController(ItemRepository itemRepository, ListRepository listRepository, UserRepository userRepository) {
        this.itemRepository = itemRepository;
        this.listRepository = listRepository;
        this.userRepository = userRepository;
    }

    @PostMapping("/create/{listId}")
    public String createTodo(@ModelAttribute TodoItem todoItem,
                             @PathVariable Integer listId) {

        // Hitta listan
        var list = listRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("Can't find list"));

        // Länkar item till listan
        todoItem.setTodoList(list);

        // Sparar item
        itemRepository.save(todoItem);

        // Redirectar tillbaks till list-details
        return "redirect:/lists/" + listId;

    }

    // Behöver vara POST för thymeleaf forms supportar inte PUT
    // BARA GET OCH POST
    @PostMapping("/{todoId}/complete")
    public String completeTodo(@PathVariable Integer todoId){

        var todo = itemRepository.findById(todoId)
                .orElseThrow(()-> new RuntimeException("Can't find specific todo"));

        todo.setDone(true);


        itemRepository.save(todo);

        return "redirect:/lists/" + todo.getTodoList().getId();

    }

    @PostMapping("/{todoId}/delete")
    public String deleteTodo(@PathVariable Integer todoId){

        var todo = itemRepository.findById(todoId)
                .orElseThrow(() -> new RuntimeException("Can't find specific todo"));

        itemRepository.delete(todo);

        return "redirect:/lists/" + todo.getTodoList().getId();
    }

}
