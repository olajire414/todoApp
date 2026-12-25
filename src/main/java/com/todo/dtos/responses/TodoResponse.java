package com.todo.dtos.responses;

import com.todo.data.models.TodoStatus;
import lombok.Data;

@Data
public class TodoResponse {

    private String id;
    private String title;
    private String description;
    private TodoStatus status;
}
