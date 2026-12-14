package com.todo.services;

import com.todo.data.models.Todo;

public interface TodoService {
    void createTodo(Todo todo);
    Todo getAllTodos();
    Todo getTodoById(String id);
    void deleteTodo(String id);






}
