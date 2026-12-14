package com.todo.data.repositories;

import com.todo.data.models.Todo;
import com.todo.data.models.TodoStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@DataMongoTest(properties = {"spring.data.mongodb.uri=mongodb://localhost:27017/todo_test_db"})
class TodoRepositoryTest {
    @Autowired
    TodoRepository todoRepository;

    @Test
    void testShouldGenerateIdWhenTodoIsSaved() {
        Todo todo1 = new Todo();
        todo1.setTitle("title1");
        todo1.setDescription("description1");
        todo1.setStatus(TodoStatus.PENDING);
        Todo savedTodo = todoRepository.save(todo1);
        assertNotNull(savedTodo.getId());

    }

    @Test
    void testThatRetrievedSavedTodo() {
        Todo todo1 = new Todo();
        todo1.setTitle("title1");
        todo1.setDescription("description1");
        todo1.setStatus(TodoStatus.PENDING);
        Todo savedTodo = todoRepository.save(todo1);
        Optional<Todo> result = todoRepository.findById(savedTodo.getId());
        assertTrue(result.isPresent());
        Todo retrievedTodo = result.get();
        assertEquals("title1", retrievedTodo.getTitle());

    }

    @Test
    void testThatDeletesTodoById() {
        Todo todo1 = new Todo();
        todo1.setTitle("title1");
        todo1.setDescription("description1");
        todo1.setStatus(TodoStatus.PENDING);
        Todo savedTodo = todoRepository.save(todo1);
        todoRepository.deleteById(savedTodo.getId());
        todoRepository.existsById(savedTodo.getId());
        assertFalse(todoRepository.existsById(savedTodo.getId()));






    }



}