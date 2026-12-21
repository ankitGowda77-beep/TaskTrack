
package com.tasktrack.tasktrack.service;

import com.tasktrack.tasktrack.entity.Task;
import java.util.List;

public interface TaskService {

    Task createTask(Task task);

    List<Task> getAllTasks();

    Task getTaskById(Long id);

    Task updateTask(Long id, Task task);

    void deleteTask(Long id);

    Task updateTaskStatus(Long id, String status);
}

