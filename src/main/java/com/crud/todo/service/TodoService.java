package com.crud.todo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.crud.todo.exception.RecordNotFoundException;
import com.crud.todo.model.TodoEntity;
import com.crud.todo.repository.TodoRepository;

@Service
public class TodoService {

    @Autowired
    private TodoRepository repository;

    // 🔹 Get all todos
    public List<TodoEntity> getAllTodo() {
        List<TodoEntity> result = (List<TodoEntity>) repository.findAll();

        if (!result.isEmpty()) {
            return result;
        } else {
            return new ArrayList<>();
        }
    }

    // 🔹 Get todo by ID
    public TodoEntity getTodoById(Long id) throws RecordNotFoundException {
        Optional<TodoEntity> todo = repository.findById(id);

        if (todo.isPresent()) {
            return todo.get();
        } else {
            throw new RecordNotFoundException("No Todo found by this given ID");
        }
    }

    // 🔹 Create or Update Todo
    public TodoEntity createOrUpdateTodo(TodoEntity entity) {

        if (entity.getId() == null) {
            return repository.save(entity);
        } else {
            Optional<TodoEntity> todo = repository.findById(entity.getId());

            if (todo.isPresent()) {
                TodoEntity newTodo = todo.get();

                newTodo.setTaskName(entity.getTaskName());
                newTodo.setResponsible(entity.getResponsible());

                return repository.save(newTodo);
            } else {
                return repository.save(entity);
            }
        }
    }

    // 🔹 Delete Todo
    public void deleteTodoById(Long id) throws RecordNotFoundException {
        Optional<TodoEntity> todo = repository.findById(id);

        if (todo.isPresent()) {
            repository.deleteById(id);
        } else {
            throw new RecordNotFoundException("No Todo found by this given ID");
        }
    }
}