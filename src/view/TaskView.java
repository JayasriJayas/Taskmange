package view;

import model.Task;

import java.util.List;

public class TaskView {

    public void showMenu() {
        System.out.println("\n--- TASK MENU ---");
        System.out.println("1) Create Task");
        System.out.println("2) List Tasks");
        System.out.println("3) Update Task");
        System.out.println("4) Assign User to Task");
        System.out.println("5) Delete Task");
        System.out.println("6) Remove Assigned User");
        System.out.println("0) Back");
        System.out.print("Select option: ");
    }

    public void promptTitle() {
        System.out.print("Enter Task Title: ");
    }

    public void promptDescription() {
        System.out.print("Enter Task Description: ");
    }

    public void promptPriority() {
        System.out.print("Enter Priority (LOW/MEDIUM/HIGH): ");
    }

    public void promptStatus() {
        System.out.print("Enter Status (TODO/IN_PROGRESS/DONE): ");
    }

    public void promptDueDate() {
        System.out.print("Enter Due Date (YYYY-MM-DD or blank): ");
    }

    public void showCreated() {
        System.out.println("Task created successfully!");
    }

    public void showList(List<Task> tasks) {
        System.out.println("\n--- TASK LIST ---");

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        int index = 1;
        for (Task t : tasks) {
            System.out.println("[" + index + "] " + t.getTitle() + " - " + t.getStatus());
            index++;
        }
    }

    public void promptTaskIndex() {
        System.out.print("Select task index: ");
    }

    public void showInvalid() {
        System.out.println("Invalid option.");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }

    public void showUpdated() {
        System.out.println("Task updated successfully!");
    }

    public void showDeleted() {
        System.out.println("Task deleted successfully!");
    }

    public void promptAssignUser() {
        System.out.print("Enter User ID to assign: ");
    }

    public void showAssigned() {
        System.out.println("User assigned successfully!");
    }

    public void showRemoved() {
        System.out.println("User removed from task successfully!");
    }

    public void showUpdateMenu() {
        System.out.println("\n--- UPDATE TASK ---");
        System.out.println("1) Title");
        System.out.println("2) Description");
        System.out.println("3) Status");
        System.out.println("4) Priority");
        System.out.println("5) Due Date");
        System.out.println("0) Cancel");
        System.out.print("Select option: ");
    }
    
    public void showUserTasks(List<Task> tasks) {

        if (tasks.isEmpty()) {
            System.out.println("No tasks assigned.");
            return;
        }
        System.out.println("----- MY TASKS -----");
        for (Task t : tasks) {
            System.out.println("Task ID : " + t.getTaskId());
            System.out.println("Title   : " + t.getTitle());
            System.out.println("Status  : " + t.getStatus());
            System.out.println("---------------------");
        }
    }
}
