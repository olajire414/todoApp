package com.todo.controllers;

import com.todo.data.models.Todo;
import com.todo.dtos.requests.TodoRequest;
import com.todo.dtos.responses.TodoResponse;
import com.todo.services.TodoService;
import com.todo.utils.TodoMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.todo.utils.TodoMapper.mapResponseTo;


@RestController
@CrossOrigin(origins = "/* your front-end's address */")
@RequestMapping("/api/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }


    @PostMapping
    public ResponseEntity<TodoResponse> createTodo(@Valid @RequestBody TodoRequest todoRequest) {
        Todo todo = todoService.createTodo(todoRequest);
        return new ResponseEntity<>(mapResponseTo(todo), HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<TodoResponse>> getAllTodos(){
        List<TodoResponse> todos = todoService.getAllTodos()
                .stream()
                .map(TodoMapper::mapResponseTo)
                .toList();
        return ResponseEntity.ok(todos);

    }


    @GetMapping("/{id}")
    public ResponseEntity<TodoResponse> getTodoById(@PathVariable String id) {
        Todo todo = todoService.getTodoById(id);
        return ResponseEntity.ok(mapResponseTo(todo));

    }

    @PutMapping("/{id}")
    public ResponseEntity<TodoResponse> updateTodo( @PathVariable String id,@Valid @RequestBody TodoRequest todoRequest) {
        Todo updatedTodo = todoService.updateTodo(id,todoRequest);
        return ResponseEntity.ok(TodoMapper.mapResponseTo(updatedTodo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable String id){
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();



    }












}