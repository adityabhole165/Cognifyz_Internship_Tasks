package main.code.com;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
	 private int id;
	    private String title;
	    private String description;
	    private String status;
	    private LocalDateTime createdDate;
	    private LocalDateTime updatedDate;
	    
	    // Constructor for new task
	    public Task(int id, String title, String description, String status, 
	                LocalDateTime createdDate, LocalDateTime updatedDate) {
	        this.id = id;
	        this.title = title;
	        this.description = description;
	        this.status = status;
	        this.createdDate = createdDate;
	        this.updatedDate = updatedDate;
	    }
	    
	    // Getters and Setters
	    public int getId() {
	        return id;
	    }
	    
	    public String getTitle() {
	        return title;
	    }
	    
	    public void setTitle(String title) {
	        this.title = title;
	        this.updatedDate = LocalDateTime.now();
	    }
	    
	    public String getDescription() {
	        return description;
	    }
	    
	    public void setDescription(String description) {
	        this.description = description;
	        this.updatedDate = LocalDateTime.now();
	    }
	    
	    public String getStatus() {
	        return status;
	    }
	    
	    public void setStatus(String status) {
	        this.status = status;
	        this.updatedDate = LocalDateTime.now();
	    }
	    
	    public LocalDateTime getCreatedDate() {
	        return createdDate;
	    }
	    
	    public LocalDateTime getUpdatedDate() {
	        return updatedDate;
	    }
	    
	    @Override
	    public String toString() {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	        return String.format(
	            "Task #%d\n" +
	            "Title: %s\n" +
	            "Description: %s\n" +
	            "Status: %s\n" +
	            "Created: %s\n" +
	            "Updated: %s\n" +
	            "-----------------------------------",
	            id, title, description, status,
	            createdDate.format(formatter),
	            updatedDate.format(formatter)
	        );
	    }
	    
	    // For compact display in lists
	    public String toCompactString() {
	        return String.format("[%d] %s - %s (Status: %s)", 
	            id, title, 
	            description.length() > 50 ? description.substring(0, 47) + "..." : description,
	            status);
	    }

}
