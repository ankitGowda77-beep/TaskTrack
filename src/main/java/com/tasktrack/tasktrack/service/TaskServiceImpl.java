
package com.tasktrack.tasktrack.service;

import com.tasktrack.tasktrack.exception.ResourceNotFoundException;
import com.tasktrack.tasktrack.entity.Task;
import com.tasktrack.tasktrack.repository.TaskRepository;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Set;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    private static final Set<String> VALID_STATUSES =
            Set.of("Pending", "In Progress", "Completed");

    private static final Set<String> VALID_PRIORITIES =
            Set.of("Low", "Medium", "High");

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    private void validateTask(Task task) {

        if (task.getStatus() == null ||
                !VALID_STATUSES.contains(task.getStatus())) {
            throw new IllegalArgumentException(
                    "Invalid status. Allowed values: Pending, In Progress, Completed"
            );
        }

        if (task.getPriority() == null ||
                !VALID_PRIORITIES.contains(task.getPriority())) {
            throw new IllegalArgumentException(
                    "Invalid priority. Allowed values: Low, Medium, High"
            );
        }
    }

    @Override
    public Task createTask(Task task) {
        validateTask(task);
        return taskRepository.save(task);
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    @Override
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found with ID: " + id
                        ));
    }

    @Override
    public Task updateTask(Long id, Task updatedTask) {

        validateTask(updatedTask);

        Task existingTask = getTaskById(id);

        existingTask.setTitle(updatedTask.getTitle());
        existingTask.setDescription(updatedTask.getDescription());
        existingTask.setStatus(updatedTask.getStatus());
        existingTask.setPriority(updatedTask.getPriority());
        existingTask.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(existingTask);
    }

    @Override
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    @Override
    public Task updateTaskStatus(Long id, String status) {

        if (status == null || !VALID_STATUSES.contains(status)) {
            throw new IllegalArgumentException(
                    "Invalid status. Allowed values: Pending, In Progress, Completed"
            );
        }

        Task task = getTaskById(id);
        task.setStatus(status);

        return taskRepository.save(task);
    }
}
