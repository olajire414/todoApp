package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.repositories.TodoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {
    @Mock
    TodoRepository todoRepository;
    @InjectMocks
    TodoServiceImpl todoService;

  @Test
  void testThatCreateTwoTodoObjects(){
      List<Todo> todos = new ArrayList<>();
      Todo todo1 = new Todo();
      Todo todo2 = new Todo();
      todos.add(todo1);
      todos.add(todo2);
      when(todoRepository.findAll()).thenReturn();





  }





}