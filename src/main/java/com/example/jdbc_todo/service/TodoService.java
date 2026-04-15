package com.example.jdbc_todo.service;

import com.example.jdbc_todo.dao.TodoRepository;
import com.example.jdbc_todo.model.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class TodoService {

    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAl();
    }

    public int createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    public Todo getTodoById(Integer id) {
        return todoRepository.findById(id);
    }

    public int updateTodo(Todo todo) {
        return todoRepository.update(todo);
    }

    public int deleteTodo(Integer id) {
        return todoRepository.deleteByID(id);
    }
}
