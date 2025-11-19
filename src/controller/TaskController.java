package controller;

import model.Task;
import model.User;
import model.Project;
import service.TaskService;
import view.TaskView;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class TaskController {

    private final TaskService taskService;
    private final TaskView taskView;
    private final Scanner scanner;

    public TaskController(TaskService taskService, TaskView taskView, Scanner scanner) {
        this.taskService = taskService;
        this.taskView = taskView;
        this.scanner = scanner;
    }

    public void showMenu(User currentUser, Project currentProject) {
        while (true) {
            taskView.showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": createTask(currentUser, currentProject); 
                break;
                case "2": listTasks(currentProject); 
                break;
                case "3": updateTask(currentProject); 
                break;
                case "4": assignTask(currentProject); 
                break;
                case "5": deleteTask(currentProject);
                break;
                case "6": removeAssignedUser(currentProject); 
                break;
                case "0": return;
                default: taskView.showInvalid();
            }
        }
    }

    private Task selectTaskByIndex(Project project) throws SQLException {
        List<Task> tasks = taskService.listByProject(project.getProjectId());
        taskView.showList(tasks);

        if (tasks.isEmpty()) {
        	return null;
        }

        taskView.promptTaskIndex();
        String input = scanner.nextLine().trim();

        int index;
        try { 
        	index = Integer.parseInt(input); 
        }
        catch (Exception e) { 
        	taskView.showError("Invalid index."); 
        	return null; 
        }

        if (index < 1 || index > tasks.size()) {
            taskView.showError("Invalid index.");
            return null;
        }

        return tasks.get(index - 1); 
    }

    private void createTask(User currentUser, Project project) {
        taskView.promptTitle();
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) { taskView.showError("Title cannot be empty."); return; }

        taskView.promptDescription();
        String desc = scanner.nextLine().trim();

        taskView.promptStatus();
        String status = scanner.nextLine().trim();

        taskView.promptPriority();
        String priority = scanner.nextLine().trim();

        taskView.promptDueDate();
        String dueInput = scanner.nextLine().trim();

        LocalDate dueDate = dueInput.isEmpty() ? null : LocalDate.parse(dueInput);

        Task t = new Task();
        t.setTitle(title);
        t.setDescription(desc);
        t.setStatus(status);
        t.setPriority(priority);
        t.setDueDate(dueDate);
        t.setProjectId(project.getProjectId());
        t.setCreatedBy(currentUser.getUserId());

        try {
            if (taskService.create(t)) {
            	taskView.showCreated();
            }
        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void listTasks(Project project) {
        try {
            List<Task> tasks = taskService.listByProject(project.getProjectId());
            taskView.showList(tasks);
        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void updateTask(Project project) {
        try {
            Task task = selectTaskByIndex(project);
            if (task == null) {
            	return;
            }

            taskView.showUpdateMenu();
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    taskView.promptTitle();
                    task.setTitle(scanner.nextLine().trim());
                    break;

                case "2":
                    taskView.promptDescription();
                    task.setDescription(scanner.nextLine().trim());
                    break;

                case "3":
                    taskView.promptStatus();
                    task.setStatus(scanner.nextLine().trim());
                    break;

                case "4":
                    taskView.promptPriority();
                    task.setPriority(scanner.nextLine().trim());
                    break;

                case "5":
                    taskView.promptDueDate();
                    String input = scanner.nextLine().trim();
                    task.setDueDate(input.isEmpty() ? null : LocalDate.parse(input));
                    break;

                case "0": return;

                default:
                    taskView.showInvalid();
                    return;
            }

            if (taskService.update(task)) {
            	taskView.showUpdated();
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void deleteTask(Project project) {
        try {
            Task task = selectTaskByIndex(project);
            if (task == null) {
            	return;
            }

            if (taskService.delete(task.getTaskId())) {
                taskView.showDeleted();
            }
        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void assignTask(Project project) {
        try {
            Task task = selectTaskByIndex(project);
            if (task == null) {
            	return;
            }

            taskView.promptAssignUser();
            int userId = Integer.parseInt(scanner.nextLine().trim());

            if (taskService.assignTask(task.getTaskId(), userId)) {
                taskView.showAssigned();
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void removeAssignedUser(Project project) {
        try {
            Task task = selectTaskByIndex(project);
            if (task == null) {
            	return;
            }

            taskView.promptAssignUser(); 
            int userId = Integer.parseInt(scanner.nextLine().trim());

            if (taskService.removeAssignee(task.getTaskId(), userId)) {
                taskView.showRemoved();
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }
    
    public void viewTasksAssignedToUser(int userId) throws SQLException {
        List<Task> tasks = taskService.getTasksAssignedToUser(userId);
        taskView.showUserTasks(tasks);  
    }

}
