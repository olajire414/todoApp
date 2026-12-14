package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.dtos.requests.TodoRequest;

public interface TodoService {
    Todo createTodo(TodoRequest todoRequest);
    Todo getAllTodos();
    Todo getTodoById(String id);
    void deleteTodo(String id);






}
