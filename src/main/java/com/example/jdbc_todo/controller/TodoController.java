package com.example.jdbc_todo.controller;

import com.example.jdbc_todo.model.Todo;
import com.example.jdbc_todo.service.TodoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping(path = "/")
    public String getTodos(Model model) {
        List<Todo> allTodos = todoService.getAllTodos();
        model.addAttribute("todos", allTodos);
        return "todo_view";
    }

    @GetMapping(path = "/add-todo")
    public String addTodo(Model model) {
        Todo todo = new Todo();
        model.addAttribute("todo", todo);
        return "todo_add";
    }

    @PostMapping(path = "/save-todo")
    public String saveTodo(@ModelAttribute("todo") Todo todo) {
        todoService.createTodo(todo);
        return "redirect:/";
    }

    @GetMapping(path = "/updateform-todo/{id}")
    public String updateFormTodo(@PathVariable("id") Integer id, Model model) {
        Todo todoById = todoService.getTodoById(id);
        model.addAttribute("todo", todoById);
        return "todo_update";
    }

    @PostMapping(path = "/update-todo")
    public String updateTodo(@ModelAttribute("todo") Todo todo) {
        todoService.updateTodo(todo);
        return "redirect:/";
    }

    @GetMapping(path = "/delete-todo/{id}")
    public String deleteTodo(@PathVariable("id") Integer id) {
        todoService.deleteTodo(id);
        return "redirect:/";
    }
}
