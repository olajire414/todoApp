package com.todo.dtos.responses;

import lombok.Data;

@Data
public class TodoResponse {

    private String id;
    private String title;
    private String description;
}
