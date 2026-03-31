package com.crud.todo.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.crud.todo.exception.RecordNotFoundException;
import com.crud.todo.model.TodoEntity;
import com.crud.todo.service.TodoService;

@Controller
@RequestMapping("/")
public class TodoController {

    @Autowired
    TodoService service;

    // 🔹 Get all todos
    @RequestMapping
    public String getAllTodo(Model model) {
        List<TodoEntity> list = service.getAllTodo();
        model.addAttribute("todo", list);
        return "all-todo";
    }

    // 🔹 Edit / Create page
    @RequestMapping(path = {"/edit", "/edit/{id}"})
    public String editEmployeeById(Model model,
                                   @PathVariable("id") Optional<Long> id)
            throws RecordNotFoundException {

        if (id.isPresent()) {
            TodoEntity entity = service.getTodoById(id.get());
            model.addAttribute("todo", entity);
        } else {
            model.addAttribute("todo", new TodoEntity());
        }

        return "add-todo";
    }

    // 🔹 Delete todo
    @RequestMapping(path = {"/delete/{id}"})
    public String deleteTodoById(Model model,
                                 @PathVariable("id") Long id)
            throws RecordNotFoundException {

        service.deleteTodoById(id);
        return "redirect:/";
    }

    // 🔹 Create or Update todo
    @RequestMapping(path = "/createTodo", method = RequestMethod.POST)
    public String createOrUpdateTodo(TodoEntity todo) {
        service.createOrUpdateTodo(todo);
        return "redirect:/";
    }
}