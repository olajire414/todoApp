package com.todo.services;

import com.todo.data.models.Todo;
import com.todo.data.repositories.TodoRepository;
import com.todo.dtos.requests.TodoRequest;
import com.todo.exceptions.TodoNotFoundExceptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static com.todo.utils.TodoMapper.mapRequest;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {
    @Mock
    TodoRepository todoRepository;
    @InjectMocks
    TodoServiceImpl todoService;

  @Test
  void testShouldReturnTwoTodosWhenGetAllTodosIsCalled(){
      Todo todo1 = new Todo();
      Todo todo2 = new Todo();
      List<Todo> expectedTodos = List.of(todo1, todo2);
      when(todoRepository.findAll()).thenReturn(expectedTodos);
      List <Todo> actualTodos = todoService.getAllTodos();
      verify(todoRepository).findAll();
      assertEquals(2, actualTodos.size());

  }

  @Test
  void testShouldSaveAndReturnTodo(){
      TodoRequest todoRequest = new TodoRequest();
      todoRequest.setTitle("Read Java");
      todoRequest.setDescription("Understand exception handling");

      Todo todo  = mapRequest(todoRequest);
      when(todoRepository.save(any(Todo.class))).thenReturn(todo);

      Todo actualTodo = todoService.createTodo(todoRequest);
      verify(todoRepository).save(any(Todo.class));
      assertEquals("Read Java", actualTodo.getTitle());
      assertEquals("Understand exception handling", actualTodo.getDescription());

  }

  @Test
    void testShouldReturnTodoWhenIdExists(){
      Todo todo = new Todo();
      todo.setId("123");
      todo.setTitle("Read Java");
      todo.setDescription("Understand exception handling");

      when(todoRepository.findById("123")).thenReturn(Optional.of(todo));
      Todo retrievedTodo = todoService.getTodoById("123");
      verify(todoRepository).findById("123");

      assertEquals("123", retrievedTodo.getId());

    }

    @Test
    void testShouldThrowExceptionWhenTodoDoesNotExist(){

      when(todoRepository.findById("999")).thenReturn(Optional.empty());
      assertThrows(RuntimeException.class,() -> todoService.getTodoById("999")
      );
        verify(todoRepository).findById("999");

    }

    @Test
    void testShouldDeleteTodoWhenTodoExists(){
      when(todoRepository.existsById("123")).thenReturn(true);
      todoService.deleteTodo("123");
      verify(todoRepository).existsById("123");
      verify(todoRepository).deleteById("123");
    }

    @Test
    void testShouldThrowExceptionWhenDeletingMissingTodo(){
      when(todoRepository.existsById("990")).thenReturn(false);
      assertThrows(TodoNotFoundExceptions.class,() -> todoService.deleteTodo("990"));
      verify(todoRepository).existsById("990");
      verify(todoRepository, never()).deleteById("990");
    }





}