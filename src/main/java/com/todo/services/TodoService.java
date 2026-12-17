package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.dtos.requests.TodoRequest;

import java.util.List;

public interface TodoService {
    Todo createTodo(TodoRequest todoRequest);
    List <Todo> getAllTodos();
    Todo getTodoById(String id);
    void deleteTodo(String id);
    Todo updateTodo(String id, TodoRequest todoRequest);






}
