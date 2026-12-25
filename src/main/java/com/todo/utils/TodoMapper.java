package com.todo.utils;

import com.todo.data.models.Todo;
import com.todo.dtos.requests.TodoRequest;
import com.todo.dtos.responses.TodoResponse;

public class TodoMapper {
    public static Todo mapRequest(TodoRequest todoRequest) {
        Todo todo = new Todo();
        todo.setTitle(todoRequest.getTitle());
        todo.setDescription(todoRequest.getDescription());

    return todo;
    }

    public static TodoResponse mapResponseTo(Todo todo){

        TodoResponse todoResponse = new TodoResponse();
        todoResponse.setId(todo.getId());
        todoResponse.setTitle(todo.getTitle());
        todoResponse.setDescription(todo.getDescription());
        todoResponse.setStatus(todo.getStatus());
        return todoResponse;

    }



}
