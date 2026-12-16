package com.todo.dtos.requests;

import lombok.Data;

@Data
public class TodoResponse {
    private String id;
    private String title;
    private String description;


}
