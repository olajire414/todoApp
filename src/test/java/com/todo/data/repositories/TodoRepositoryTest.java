package com.todo.data.repositories;

import com.todo.data.models.Todo;
import com.todo.data.models.TodoStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.data.mongo.DataMongoTest;

import static org.junit.jupiter.api.Assertions.*;


@DataMongoTest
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
        Todo retrievedTodo = todoRepository.findById(savedTodo.getId()).get();
        assertEquals(savedTodo,retrievedTodo);

    }



}