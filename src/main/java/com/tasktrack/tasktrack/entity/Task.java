
package com.tasktrack.tasktrack.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Schema(description = "Task entity containing task management details")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique task ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Task title cannot be empty")
    @Size(max = 255, message = "Task title cannot exceed 255 characters")
    @Column(nullable = false)
    @Schema(description = "Title of the task", example = "Learn Spring Boot", requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @Column(columnDefinition = "TEXT")
    @Schema(description = "Detailed task description", example = "Build REST APIs using Spring Boot")
    private String description;

    @Column(columnDefinition = "ENUM('Pending','In Progress','Completed')")
    @Schema(description = "Current task status", example = "Pending", allowableValues = {"Pending", "In Progress", "Completed"})
    private String status = "Pending";

    @Column(columnDefinition = "ENUM('Low','Medium','High')")
    @Schema(description = "Task priority level", example = "High", allowableValues = {"Low", "Medium", "High"})
    private String priority = "Medium";

    @Column(name = "due_date")
    @Schema(description = "Task due date", example = "2026-12-28")
    private LocalDate dueDate;

    @Column(name = "created_at", nullable = false, updatable = false)
    @Schema(description = "Date and time when the task was created", example = "2026-12-21T14:30:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    @Schema(description = "Date and time when the task was last updated", example = "2026-12-21T15:00:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Task() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}
