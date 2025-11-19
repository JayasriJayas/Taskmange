package controller;

import model.User;
import view.DashboardView;

import java.sql.SQLException;
import java.util.Scanner;

import enums.Role;

public class DashboardController {

    private final DashboardView dashboardView;
    private final Scanner scanner;

    private final WorkspaceController workspaceController;
    private final ProjectController projectController;
    private final TaskController taskController;

    private final AdminController adminController;

    public DashboardController(DashboardView dashboardView,Scanner scanner,WorkspaceController workspaceController,
            ProjectController projectController,TaskController taskController,AdminController adminController) {
        this.dashboardView = dashboardView;
        this.scanner = scanner;
        this.workspaceController = workspaceController;
        this.projectController = projectController;
        this.taskController = taskController;
        this.adminController = adminController;
    }

    public void showDashboard(User user) throws Exception{

        while (true) {

            dashboardView.showMainMenu(user);
            String choice = scanner.nextLine().trim();

            Role role = user.getRole();

            switch (role) {

                case GLOBAL_ADMIN:
                    if (handleGlobalAdminMenu(choice, user)) {
                    	return;
                    }
                    break;

                case ADMIN:
                    if (handleAdminMenu(choice, user)) {
                    	return;
                    }
                    break;

                default:
                    if (handleUserMenu(choice, user)) {
                    	return;
                    }
            }
        }
    }

    private boolean handleGlobalAdminMenu(String choice, User user)throws Exception {

        switch (choice) {
            case "1":
                workspaceMenu(user);
                break;

            case "2":
                adminController.createAdmin(user);
                break;

            case "3":
                adminController.createUser(user);
                break;

            case "4":
                adminController.listAllUsers(user);
                break;

            case "5":
                adminController.deleteAnyUser();
                break;

            case "0":
                System.out.println("Logout");
                return true;

            default:
                System.out.println("Invalid option!");
        }
        return false;
    }

    private boolean handleAdminMenu(String choice, User user) throws SQLException {

        switch (choice) {
            case "1":
                workspaceMenu(user);
                break;

            case "2":
                adminController.createUser(user);
                break;

            case "3":
                adminController.listUsersInOrg(user);
                break;

            case "4":
                adminController.deleteUserInOrg(user);
                break;

            case "0":
                System.out.println("Logout");
                return true;

            default:
                System.out.println("Invalid option!");
        }
        return false;
    }

    private boolean handleUserMenu(String choice, User user) throws SQLException {

        switch (choice) {
            case "1":
                workspaceMenu(user);
                break;

            case "2":
                System.out.println("My Assigned Tasks:");
                taskController.viewTasksAssignedToUser(user.getUserId());
                break;

            case "0":
                System.out.println("Logout");
                return true;

            default:
                System.out.println("Invalid option!");
        }
        return false;
    }

    private void workspaceMenu(User user) {

        var ws = workspaceController.showMenu(user);
        if (ws.isEmpty()) {
        	return;
        }

        var project = projectController.showMenu(user, ws.get());
        if (project.isEmpty()) {
        	return;
        }

        taskController.showMenu(user, project.get());
    }
}
