package com.example.demo.controllers;

import com.example.demo.entities.TodoItem;
import com.example.demo.exceptions.ListNotFoundException;
import com.example.demo.exceptions.TodoNotFoundException;
import com.example.demo.exceptions.UserNotFoundException;
import com.example.demo.repositories.ItemRepository;
import com.example.demo.repositories.ListRepository;
import com.example.demo.repositories.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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
    public String createTodo(@Valid @ModelAttribute TodoItem todoItem,
                             BindingResult result,
                             @PathVariable Integer listId,
                             Principal principal,
                             Model model) {

        // Get the logged-in user
        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new);

        // Fetch the list and enforce ownership
        var list = listRepository.findByIdAndUser(listId, user)
                .orElseThrow(ListNotFoundException::new);

        if (result.hasErrors()) {
            model.addAttribute("list", list);
            model.addAttribute("todoItems", itemRepository.findByTodoList(list));
            model.addAttribute("todoItem", todoItem);

            return "list-details";
        }

        todoItem.setTodoList(list);
        itemRepository.save(todoItem);

        return "redirect:/lists/" + listId;
    }

    @PostMapping("/{todoId}/complete")
    public String completeTodo(@PathVariable Integer todoId, Principal principal) {

        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new);

        // Ensure the todo belongs to one of the user's lists
        var todo = itemRepository.findById(todoId)
                .filter(t -> t.getTodoList().getUser().equals(user))
                .orElseThrow(TodoNotFoundException::new);

        todo.setDone(true);
        itemRepository.save(todo);

        return "redirect:/lists/" + todo.getTodoList().getId();
    }

    @PostMapping("/{todoId}/delete")
    public String deleteTodo(@PathVariable Integer todoId, Principal principal) {

        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new);

        // Ensure the todo belongs to one of the user's lists
        var todo = itemRepository.findById(todoId)
                .filter(t -> t.getTodoList().getUser().equals(user))
                .orElseThrow(TodoNotFoundException::new);

        itemRepository.delete(todo);

        return "redirect:/lists/" + todo.getTodoList().getId();
    }

}
