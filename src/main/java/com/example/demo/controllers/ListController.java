package com.example.demo.controllers;

import com.example.demo.entities.TodoList;
import com.example.demo.entities.TodoItem;
import com.example.demo.exceptions.ListNotFoundException;
import com.example.demo.exceptions.UserNotFoundException;
import com.example.demo.repositories.ItemRepository;
import com.example.demo.repositories.ListRepository;
import com.example.demo.repositories.UserRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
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
    public String getAllLists(Model model, Principal principal) {
        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new);

        List<TodoList> lists = listRepository.findByUser(user); // <-- only user's lists
        model.addAttribute("lists", lists);
        model.addAttribute("list", new TodoList());
        return "dashboard";
    }


    // Display a single list with its items
    @GetMapping("/{id}")
    public String getListDetails(@PathVariable Integer id, Model model, Principal principal) {
        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new);

        TodoList list = listRepository.findByIdAndUser(id, user)
                .orElseThrow(ListNotFoundException::new); // <-- ensures ownership

        List<TodoItem> todoItems = itemRepository.findByTodoList(list);

        model.addAttribute("list", list);
        model.addAttribute("todoItems", todoItems);
        model.addAttribute("todoItem", new TodoItem());

        return "list-details";
    }



    // Handle creating a new todo list
    @PostMapping("/create")
    public String createList(@Valid @ModelAttribute("list") TodoList todoList,
                             BindingResult result,
                             Principal principal,
                             Model model) {

        if (result.hasErrors()) {
            var user = userRepository.findByUsername(principal.getName())
                            .orElseThrow(UserNotFoundException::new);

            model.addAttribute("lists", listRepository.findByUser(user));
            model.addAttribute("username", principal.getName());

            return "dashboard";
        }

        // hitta inloggade user
        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new); // Min egna error exception

        // lägg user till nya lista
        todoList.setUser(user);

        // spara listan i databasen
        listRepository.save(todoList);

        // redirect tbx till dashboard
        return "redirect:/dashboard";
    }

    @PostMapping("/{listId}/delete")
    public String deleteList(@PathVariable Integer listId, Principal principal) {
        var user = userRepository.findByUsername(principal.getName())
                .orElseThrow(UserNotFoundException::new);

        var list = listRepository.findByIdAndUser(listId, user)
                .orElseThrow(ListNotFoundException::new); // <-- only delete if owner

        listRepository.delete(list);

        return "redirect:/dashboard";
    }


}
