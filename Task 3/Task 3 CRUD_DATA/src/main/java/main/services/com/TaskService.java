package main.services.com;

import main.code.com.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

// Service class to handle Crud operations and USES ArrayList for data storage.
public class TaskService {
	 // Make this static to ensure only one instance across the application
    private static List<Task> tasks = new ArrayList<>();
    private static int nextId = 1;
    
    public TaskService() {
        // Constructor doesn't reset the list
    }
    
    /**
     * Create a new task
     * @param title Task title
     * @param description Task description
     * @return The created task
     * @throws IllegalArgumentException if title is null or empty
     */
    public Task createTask(String title, String description) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }
        
        Task task = new Task(nextId++, title.trim(), description != null ? description.trim() : "", 
                            "PENDING", java.time.LocalDateTime.now(), java.time.LocalDateTime.now());
        tasks.add(task);
        return task;
    }
    
    /**
     * Read all tasks
     * @return List of all tasks
     */
    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }
    
    /**
     * Get task by ID
     * @param id Task ID
     * @return Optional containing task if found
     */
    public Optional<Task> getTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
    }
    
    /**
     * Update task title
     * @param id Task ID
     * @param newTitle New title
     * @return true if update was successful
     */
    public boolean updateTaskTitle(int id, String newTitle) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent() && newTitle != null && !newTitle.trim().isEmpty()) {
            taskOpt.get().setTitle(newTitle.trim());
            return true;
        }
        return false;
    }
    
    /**
     * Update task description
     * @param id Task ID
     * @param newDescription New description
     * @return true if update was successful
     */
    public boolean updateTaskDescription(int id, String newDescription) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            taskOpt.get().setDescription(newDescription != null ? newDescription.trim() : "");
            return true;
        }
        return false;
    }
    
    /**
     * Update task status
     * @param id Task ID
     * @param newStatus New status (PENDING, IN_PROGRESS, COMPLETED)
     * @return true if update was successful
     */
    public boolean updateTaskStatus(int id, String newStatus) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent() && isValidStatus(newStatus)) {
            taskOpt.get().setStatus(newStatus.toUpperCase());
            return true;
        }
        return false;
    }
    
    /**
     * Update full task details
     * @param id Task ID
     * @param title New title
     * @param description New description
     * @param status New status
     * @return true if update was successful
     */
    public boolean updateFullTask(int id, String title, String description, String status) {
        Optional<Task> taskOpt = getTaskById(id);
        if (taskOpt.isPresent()) {
            Task task = taskOpt.get();
            if (title != null && !title.trim().isEmpty()) {
                task.setTitle(title.trim());
            }
            if (description != null) {
                task.setDescription(description.trim());
            }
            if (isValidStatus(status)) {
                task.setStatus(status.toUpperCase());
            }
            return true;
        }
        return false;
    }
    
    /**
     * Delete task by ID
     * @param id Task ID
     * @return true if deletion was successful
     */
    public boolean deleteTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }
    
    /**
     * Delete all tasks
     */
    public void deleteAllTasks() {
        tasks.clear();
        nextId = 1;
    }
    
    /**
     * Get tasks by status
     * @param status Task status
     * @return List of tasks with specified status
     */
    public List<Task> getTasksByStatus(String status) {
        return tasks.stream()
                .filter(task -> task.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }
    
    /**
     * Search tasks by title (case-insensitive partial match)
     * @param keyword Search keyword
     * @return List of matching tasks
     */
    public List<Task> searchTasksByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>();
        }
        
        String searchTerm = keyword.toLowerCase().trim();
        return tasks.stream()
                .filter(task -> task.getTitle().toLowerCase().contains(searchTerm))
                .collect(Collectors.toList());
    }
    
    /**
     * Get total task count
     * @return Number of tasks
     */
    public int getTaskCount() {
        return tasks.size();
    }
    
    /**
     * Validate if status is valid
     * @param status Status to validate
     * @return true if status is valid
     */
    private boolean isValidStatus(String status) {
        if (status == null) return false;
        String upperStatus = status.toUpperCase();
        return upperStatus.equals("PENDING") || 
               upperStatus.equals("IN_PROGRESS") || 
               upperStatus.equals("COMPLETED");
    }
    
    /**
     * Get all valid statuses
     * @return Array of valid status strings
     */
    public static String[] getValidStatuses() {
        return new String[]{"PENDING", "IN_PROGRESS", "COMPLETED"};
    }
	}

