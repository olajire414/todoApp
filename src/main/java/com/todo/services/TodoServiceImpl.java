package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.repositories.TodoRepository;
import com.todo.dtos.requests.TodoRequest;
import com.todo.utils.TodoMapper;

import static com.todo.utils.TodoMapper.mapRequest;

public class TodoServiceImpl implements TodoService {
    private TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;

    }

    @Override
    public Todo createTodo(TodoRequest todoRequest) {
        Todo todo1 = mapRequest(todoRequest);
        todoRepository.save(todo1);
        return todo1;
    }

    @Override
    public Todo getAllTodos() {
        if (todoRepository.findAll().isEmpty()) {
            return null;
        }
        todoRepository.findAll();
        return null;
    }

    @Override
    public Todo getTodoById(String id) {
        if (todoRepository.existsById(id)) {
            return todoRepository.findById(id).get();
        }
        return null;
    }

    @Override
    public void deleteTodo(String id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
        }

    }
}
