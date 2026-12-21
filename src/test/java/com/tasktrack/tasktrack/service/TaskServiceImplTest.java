
package com.tasktrack.tasktrack.service;

import com.tasktrack.tasktrack.entity.Task;
import com.tasktrack.tasktrack.exception.ResourceNotFoundException;
import com.tasktrack.tasktrack.repository.TaskRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    @Test
    void testCreateTask() {
        Task task = new Task();
        task.setTitle("Learn Java");
        task.setStatus("Pending");
        task.setPriority("High");

        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.createTask(task);

        assertEquals("Learn Java", result.getTitle());
        verify(taskRepository).save(task);
    }

    @Test
    void testGetAllTasks() {
        when(taskRepository.findAll()).thenReturn(List.of(new Task()));

        List<Task> result = taskService.getAllTasks();

        assertEquals(1, result.size());
        verify(taskRepository).findAll();
    }

    @Test
    void testGetTaskById() {
        Task task = new Task();
        task.setTitle("Learn Spring Boot");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        Task result = taskService.getTaskById(1L);

        assertEquals("Learn Spring Boot", result.getTitle());
    }

    @Test
    void testGetTaskByIdNotFound() {
        when(taskRepository.findById(100L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> taskService.getTaskById(100L));
    }

    @Test
    void testUpdateTask() {
        Task existing = new Task();
        existing.setTitle("Old Title");
        existing.setStatus("Pending");
        existing.setPriority("Medium");

        Task updated = new Task();
        updated.setTitle("New Title");
        updated.setDescription("Updated description");
        updated.setStatus("In Progress");
        updated.setPriority("High");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(taskRepository.save(existing)).thenReturn(existing);

        Task result = taskService.updateTask(1L, updated);

        assertEquals("New Title", result.getTitle());
        assertEquals("In Progress", result.getStatus());
        assertEquals("High", result.getPriority());
    }

    @Test
    void testDeleteTask() {
        Task task = new Task();

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

        taskService.deleteTask(1L);

        verify(taskRepository).delete(task);
    }

    @Test
    void testUpdateTaskStatus() {
        Task task = new Task();
        task.setStatus("Pending");

        when(taskRepository.findById(1L)).thenReturn(Optional.of(task));
        when(taskRepository.save(task)).thenReturn(task);

        Task result = taskService.updateTaskStatus(1L, "Completed");

        assertEquals("Completed", result.getStatus());
        verify(taskRepository).save(task);
    }

    @Test
    void testInvalidStatus() {
        Task task = new Task();
        task.setTitle("Test");
        task.setStatus("Started");
        task.setPriority("High");

        assertThrows(IllegalArgumentException.class,
                () -> taskService.createTask(task));

        verify(taskRepository, never()).save(any(Task.class));
    }

    @Test
    void testInvalidPriority() {
        Task task = new Task();
        task.setTitle("Test");
        task.setStatus("Pending");
        task.setPriority("Urgent");

        assertThrows(IllegalArgumentException.class,
                () -> taskService.createTask(task));

        verify(taskRepository, never()).save(any(Task.class));
    }
}

