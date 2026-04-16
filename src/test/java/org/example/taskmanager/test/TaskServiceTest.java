package org.example.taskmanager.test;

import org.example.taskmanager.CreateTaskRequest;
import org.example.taskmanager.Task;
import org.example.taskmanager.TaskRepository;
import org.example.taskmanager.TaskService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class TaskServiceTest {

    private TaskService taskService;

    @BeforeEach
    void setUp() {
        taskService = new TaskService(new TaskRepository());
    }

    @Test
    void shouldCreateTask() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Prepare for interview");

        Task created = taskService.createTask(request);

        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Prepare for interview", created.getTitle());
        Assertions.assertFalse(created.isCompleted());
    }

    @Test
    void shouldReturnAllTasks() {
        CreateTaskRequest request = new CreateTaskRequest();
        request.setTitle("Task 1");
        taskService.createTask(request);

        List<Task> tasks = taskService.getAllTasks();

        Assertions.assertEquals(1, tasks.size());
    }
}