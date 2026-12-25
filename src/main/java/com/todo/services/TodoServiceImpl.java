package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.models.TodoStatus;
import com.todo.data.repositories.TodoRepository;
import com.todo.dtos.requests.TodoRequest;
import com.todo.exceptions.TodoNotFoundExceptions;
import org.springframework.stereotype.Service;
import java.util.List;
import static com.todo.utils.TodoMapper.mapRequest;

@Service
public class TodoServiceImpl implements TodoService {
    private final TodoRepository todoRepository;


    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;

    }

    @Override
    public Todo createTodo(TodoRequest todoRequest) {
        Todo todo = mapRequest(todoRequest);
        todo.setStatus(TodoStatus.PENDING);
        return todoRepository.save(todo);
    }

    @Override
    public List <Todo> getAllTodos() {
        return todoRepository.findAll();

    }

    @Override
    public Todo getTodoById(String id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundExceptions("Todo with" + id + "not found"));


    }

    @Override
    public void deleteTodo(String id) {
        if (todoRepository.existsById(id)) {
            todoRepository.deleteById(id);
        }
        else {
            throw new TodoNotFoundExceptions("Todo with id "  + id +  " not found");

        }

    }

    @Override
    public Todo updateTodo(String id, TodoRequest todoRequest) {
        Todo existingTodo =getTodoById(id);
        existingTodo.setTitle(todoRequest.getTitle());
        existingTodo.setDescription(todoRequest.getDescription());
        if (todoRequest.getStatus() != null) {
            existingTodo.setStatus(todoRequest.getStatus());
        }

        return todoRepository.save(existingTodo);
    }
}
