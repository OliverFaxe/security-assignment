package com.example.demo.controllers;

import com.example.demo.entities.TodoList;
import com.example.demo.entities.TodoItem;
import com.example.demo.repositories.ItemRepository;
import com.example.demo.repositories.ListRepository;
import com.example.demo.repositories.UserRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/lists")
public class ListController {

    private final ListRepository listRepository;
    private final ItemRepository itemRepository;
    private final UserRepository userRepository;

    public ListController(ListRepository listRepository, ItemRepository itemRepository, UserRepository userRepository) {
        this.listRepository = listRepository;
        this.itemRepository = itemRepository;
        this.userRepository = userRepository;
    }

    // Display all todo lists on dashboard
    @GetMapping
    public String getAllLists(Model model) {
        List<TodoList> lists = listRepository.findAll();
        model.addAttribute("lists", lists);
        model.addAttribute("list", new TodoList()); // for creating new list
        return "dashboard";
    }

    // Display a single list with its items
    @GetMapping("/{id}")
    public String getListDetails(@PathVariable Integer id, Model model) {
        TodoList list = listRepository.findById(id).orElseThrow();
        List<TodoItem> todoItems = itemRepository.findByTodoList(list);

        model.addAttribute("list", list);
        model.addAttribute("todoItems", todoItems);
        model.addAttribute("todoItem", new TodoItem());

        return "list-details";
    }


    // Handle creating a new todo list
    @PostMapping("/create")
    public String createList(@ModelAttribute TodoList todoList, Principal principal) {
        // hitta inloggade user
        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // lägg user till nya lista
        todoList.setUser(user);

        // spara listan i databasen
        listRepository.save(todoList);

        // redirect tbx till dashboard
        return "redirect:/dashboard";
    }

    @PostMapping("/{listId}/delete")
    public String deleteList(@PathVariable Integer listId){
        var list = listRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("Can't find list"));

        listRepository.delete(list);

        return "redirect:/dashboard";

    }

}
