
package com.tasktrack.tasktrack.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tasktrack.tasktrack.entity.Task;
import com.tasktrack.tasktrack.exception.GlobalExceptionHandler;
import com.tasktrack.tasktrack.exception.ResourceNotFoundException;
import com.tasktrack.tasktrack.service.TaskService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class TaskControllerTest {

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TaskController taskController;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(taskController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    private Task sampleTask() {
        Task task = new Task();
        task.setTitle("Learn Java");
        task.setDescription("Practice Java and Spring Boot");
        task.setStatus("Pending");
        task.setPriority("High");
        return task;
    }

    @Test
    void testCreateTask() throws Exception {
        Task task = sampleTask();

        when(taskService.createTask(any(Task.class))).thenReturn(task);

        mockMvc.perform(post("/api/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(task)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("Learn Java"));
    }

    @Test
    void testGetAllTasks() throws Exception {
        when(taskService.getAllTasks()).thenReturn(List.of(sampleTask()));

        mockMvc.perform(get("/api/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Learn Java"));
    }

    @Test
    void testGetTaskById() throws Exception {
        when(taskService.getTaskById(1L)).thenReturn(sampleTask());

        mockMvc.perform(get("/api/tasks/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Java"));
    }

    @Test
    void testUpdateTask() throws Exception {
        Task updatedTask = sampleTask();
        updatedTask.setTitle("Learn Spring Boot");

        when(taskService.updateTask(eq(1L), any(Task.class)))
                .thenReturn(updatedTask);

        mockMvc.perform(put("/api/tasks/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedTask)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Learn Spring Boot"));
    }

    @Test
    void testDeleteTask() throws Exception {
        mockMvc.perform(delete("/api/tasks/1"))
                .andExpect(status().isNoContent());

        verify(taskService).deleteTask(1L);
    }

    @Test
    void testUpdateTaskStatus() throws Exception {
        Task task = sampleTask();
        task.setStatus("Completed");

        when(taskService.updateTaskStatus(1L, "Completed"))
                .thenReturn(task);

        mockMvc.perform(patch("/api/tasks/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"Completed\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Completed"));
    }

    @Test
    void testGetTaskByIdNotFound() throws Exception {
        when(taskService.getTaskById(100L))
                .thenThrow(new ResourceNotFoundException(
                        "Task not found with ID: 100"));

        mockMvc.perform(get("/api/tasks/100"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error")
                        .value("Task not found with ID: 100"));
    }
}
