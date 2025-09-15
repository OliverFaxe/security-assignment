package com.example.demo.controllers;

import com.example.demo.entities.TodoList;
import com.example.demo.repositories.ListRepository;
import com.example.demo.repositories.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@Controller
public class UserController {

    private final UserRepository userRepository;
    private final ListRepository listRepository;

    public UserController(UserRepository userRepository, ListRepository listRepository) {
        this.userRepository = userRepository;
        this.listRepository = listRepository;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) {
        String username = principal.getName();
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        var lists = listRepository.findByUser(user);

        if (lists.isEmpty()) {
            model.addAttribute("message", "You have no current lists.");
        }

        model.addAttribute("username", username);
        model.addAttribute("lists", user.getLists());
        model.addAttribute("list", new TodoList());

        return "dashboard";
    }



}
