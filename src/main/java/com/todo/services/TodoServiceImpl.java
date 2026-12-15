package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.repositories.TodoRepository;
import com.todo.dtos.requests.TodoRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import static com.todo.utils.TodoMapper.mapRequest;
@Service
public class TodoServiceImpl implements TodoService {
    private final TodoRepository todoRepository;


    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;

    }

    @Override
    public Todo createTodo(TodoRequest todoRequest) {
        Todo todo1 = mapRequest(todoRequest);
        Todo savedTodo = todoRepository.save(todo1);
        return savedTodo;
    }

    @Override
    public List <Todo> getAllTodos() {

        return todoRepository.findAll();

    }

    @Override
    public Todo getTodoById(String id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));


    }

    @Override
    public void deleteTodo(String id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
        }
        else {
            throw new IllegalArgumentException("Todo with id " + id + " not found");

        }

    }
}
