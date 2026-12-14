package com.todo.utils;

import com.todo.data.models.Todo;
import com.todo.dtos.requests.TodoRequest;
import com.todo.dtos.requests.TodoResponse;

public class TodoMapper {
    public static Todo mapRequest(TodoRequest todoRequest) {
        Todo todo1 = new Todo();
        todo1.setTitle(todoRequest.getTitle());
        todo1.setDescription(todoRequest.getDescription());

    return todo1;
    }

    public static TodoResponse mapResponseTo(Todo todo){

        TodoResponse todoResponse = new TodoResponse();
        todoResponse.setTitle(todo.getTitle());
        todoResponse.setDescription(todo.getDescription());
        return todoResponse;

    }



}
