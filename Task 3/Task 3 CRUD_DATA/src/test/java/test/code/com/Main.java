package test.code.com;

import main.code.com.Task;
import main.services.com.TaskService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static TaskService taskService = new TaskService();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Task Management System - Cognifyz");
        System.out.println("   Where Data Meets Intelligence");
        System.out.println("=========================================");
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    createTaskMenu();
                    break;
                case 2:
                    viewAllTasksMenu();
                    break;
                case 3:
                    viewSingleTaskMenu();
                    break;
                case 4:
                    updateTaskMenu();
                    break;
                case 5:
                    deleteTaskMenu();
                    break;
                case 6:
                    searchTasksMenu();
                    break;
                case 7:
                    viewTasksByStatusMenu();
                    break;
                case 8:
                    running = false;
                    System.out.println("\nThank you for using Task Management System!");
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Create New Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. View Single Task");
        System.out.println("4. Update Task");
        System.out.println("5. Delete Task");
        System.out.println("6. Search Tasks");
        System.out.println("7. View Tasks by Status");
        System.out.println("8. Exit");
        System.out.println("================================");
    }
    
    private static void createTaskMenu() {
        System.out.println("\n--- Create New Task ---");
        String title = getStringInput("Enter task title: ");
        String description = getStringInput("Enter task description: ");
        
        try {
            Task task = taskService.createTask(title, description);
            System.out.println("\n✓ Task created successfully!");
            System.out.println(task);
            System.out.println("\n[Debug] Total tasks in system: " + taskService.getTaskCount());
        } catch (IllegalArgumentException e) {
            System.out.println("\n✗ Error: " + e.getMessage());
        }
    }
    
    private static void viewAllTasksMenu() {
        System.out.println("\n--- All Tasks ---");
        List<Task> tasks = taskService.getAllTasks();
        
        System.out.println("[Debug] Retrieving tasks, count: " + tasks.size());
        
        if (tasks.isEmpty()) {
            System.out.println("No tasks found. Create your first task!");
        } else {
            System.out.println("Total tasks: " + tasks.size() + "\n");
            for (Task task : tasks) {
                System.out.println(task.toCompactString());
            }
            System.out.println("\nTo view full details, use 'View Single Task' option.");
        }
    }
    
    private static void viewSingleTaskMenu() {
        System.out.println("\n--- View Single Task ---");
        int id = getIntInput("Enter task ID: ");
        
        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (taskOpt.isPresent()) {
            System.out.println("\n" + taskOpt.get());
        } else {
            System.out.println("\n✗ Task with ID " + id + " not found!");
        }
    }
    
    private static void updateTaskMenu() {
        System.out.println("\n--- Update Task ---");
        int id = getIntInput("Enter task ID to update: ");
        
        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (!taskOpt.isPresent()) {
            System.out.println("\n✗ Task with ID " + id + " not found!");
            return;
        }
        
        System.out.println("\nCurrent task details:");
        System.out.println(taskOpt.get());
        
        System.out.println("\nWhat would you like to update?");
        System.out.println("1. Title only");
        System.out.println("2. Description only");
        System.out.println("3. Status only");
        System.out.println("4. All fields");
        System.out.println("5. Cancel");
        
        int choice = getIntInput("Enter choice: ");
        boolean success = false;
        
        switch (choice) {
            case 1:
                String newTitle = getStringInput("Enter new title: ");
                success = taskService.updateTaskTitle(id, newTitle);
                break;
            case 2:
                String newDesc = getStringInput("Enter new description: ");
                success = taskService.updateTaskDescription(id, newDesc);
                break;
            case 3:
                displayValidStatuses();
                String newStatus = getStringInput("Enter new status: ");
                success = taskService.updateTaskStatus(id, newStatus);
                break;
            case 4:
                String title = getStringInput("Enter new title: ");
                String desc = getStringInput("Enter new description: ");
                displayValidStatuses();
                String status = getStringInput("Enter new status: ");
                success = taskService.updateFullTask(id, title, desc, status);
                break;
            case 5:
                System.out.println("Update cancelled.");
                return;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        if (success) {
            System.out.println("\n✓ Task updated successfully!");
            System.out.println(taskService.getTaskById(id).get());
        } else {
            System.out.println("\n✗ Update failed! Please check your input.");
        }
    }
    
    private static void deleteTaskMenu() {
        System.out.println("\n--- Delete Task ---");
        viewAllTasksMenu();
        
        int id = getIntInput("\nEnter task ID to delete (or 0 to cancel): ");
        if (id == 0) {
            System.out.println("Delete cancelled.");
            return;
        }
        
        Optional<Task> taskOpt = taskService.getTaskById(id);
        if (!taskOpt.isPresent()) {
            System.out.println("\n✗ Task with ID " + id + " not found!");
            return;
        }
        
        System.out.println("\nTask to delete:");
        System.out.println(taskOpt.get());
        
        String confirm = getStringInput("\nAre you sure you want to delete this task? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            boolean deleted = taskService.deleteTask(id);
            if (deleted) {
                System.out.println("\n✓ Task deleted successfully!");
            } else {
                System.out.println("\n✗ Failed to delete task!");
            }
        } else {
            System.out.println("Delete cancelled.");
        }
    }
    
    private static void searchTasksMenu() {
        System.out.println("\n--- Search Tasks ---");
        String keyword = getStringInput("Enter search keyword: ");
        
        List<Task> results = taskService.searchTasksByTitle(keyword);
        
        if (results.isEmpty()) {
            System.out.println("\nNo tasks found matching '" + keyword + "'");
        } else {
            System.out.println("\nFound " + results.size() + " task(s):");
            for (Task task : results) {
                System.out.println(task.toCompactString());
            }
        }
    }
    
    private static void viewTasksByStatusMenu() {
        System.out.println("\n--- View Tasks by Status ---");
        displayValidStatuses();
        String status = getStringInput("Enter status: ");
        
        List<Task> tasks = taskService.getTasksByStatus(status);
        
        if (tasks.isEmpty()) {
            System.out.println("\nNo tasks found with status: " + status);
        } else {
            System.out.println("\nTasks with status '" + status + "' (" + tasks.size() + "):");
            for (Task task : tasks) {
                System.out.println(task.toCompactString());
            }
        }
    }
    
    private static void displayValidStatuses() {
        String[] statuses = TaskService.getValidStatuses();
        System.out.print("Valid statuses: ");
        for (int i = 0; i < statuses.length; i++) {
            System.out.print(statuses[i]);
            if (i < statuses.length - 1) System.out.print(", ");
        }
        System.out.println();
    }
    
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
}
