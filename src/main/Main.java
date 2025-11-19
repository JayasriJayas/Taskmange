//package main;
//
//import model.User;
//
//import java.sql.Connection;
//import java.sql.SQLException;
//import java.util.Optional;
//import java.util.Scanner;
//
//import util.DBConnection;
//import controller.AdminController;
//import controller.AuthController;
//import controller.DashboardController;
//import controller.ProjectController;
//import controller.TaskController;
//import controller.WorkspaceController;
//
//import repository.UserRepository;
//import repository.TaskRepository;
//import repository.ProjectRepository;
//import repository.WorkspaceRepository;
//import repository.OrganizationRepository;
//
//import service.UserService;
//import service.ProjectService;
//import service.TaskService;
//import service.WorkspaceService;
//import service.OrganizationService;
//
//import validator.UserValidator;
//import validator.ProjectValidator;
//import validator.TaskValidator;
//import validator.WorkspaceValidator;
//import view.AdminView;
//import view.AuthView;
//import view.DashboardView;
//import view.ProjectView;
//import view.RegistrationView;
//import view.TaskView;
//import view.WorkspaceView;
//
//public class Main {
//
//    public static void main(String[] args) throws Exception {
//
//        Scanner scanner = new Scanner(System.in);
//        Connection con = DBConnection.getConnection();
//
//        UserRepository userRepo = new UserRepository(con);
//        WorkspaceRepository wsRepo = new WorkspaceRepository(con);
//        ProjectRepository projectRepo = new ProjectRepository(con);
//        TaskRepository taskRepo = new TaskRepository(con);
//        OrganizationRepository orgRepo = new OrganizationRepository();
//
//        UserValidator userValidator = new UserValidator();
//        WorkspaceValidator workspaceValidator = new WorkspaceValidator();
//        ProjectValidator projectValidator = new ProjectValidator();
//        TaskValidator taskValidator = new TaskValidator();
//
//        UserService userService = new UserService(userRepo, userValidator);
//        WorkspaceService workspaceService = new WorkspaceService(wsRepo, workspaceValidator);
//        ProjectService projectService = new ProjectService(projectRepo, wsRepo, projectValidator);
//        TaskService taskService = new TaskService(taskRepo, taskValidator);
//        OrganizationService orgService = new OrganizationService(orgRepo);
//
//        AuthView authView = new AuthView(scanner);
//        WorkspaceView workspaceView = new WorkspaceView();
//        ProjectView projectView = new ProjectView();
//        TaskView taskView = new TaskView();
//        RegistrationView regView = new RegistrationView(scanner);
//        AdminView adminView = new AdminView();
//        DashboardView dashboardView = new DashboardView();
//        
//        AuthController authController = new AuthController(userService, orgService, authView,regView);
//        WorkspaceController workspaceController = new WorkspaceController(workspaceService, workspaceView, scanner);
//        ProjectController projectController = new ProjectController(projectService, projectView, scanner);
//        TaskController taskController = new TaskController(taskService, taskView, scanner);
//        AdminController adminController = new AdminController(userService, dashboardView, adminView, scanner);
//        DashboardController dashboardController =new DashboardController(dashboardView,scanner,workspaceController,projectController,taskController,adminController);
//
//        while (true) {
//            System.out.println("\n--- MAIN MENU ---");
//            System.out.println("1) Authentication");
//            System.out.println("0) Exit");
//            System.out.print("Select option: ");
//            String choice = scanner.nextLine().trim();
//
//
//            switch (choice) {
//
//                case "1": {
//                    Optional<User> loggedUser = authController.showAuthMenu();
//                    if (loggedUser.isPresent()) {
//                        dashboardController.showDashboard(loggedUser.get());
//                    }
//                    break;
//                }
//
//                case "0":
//                    System.out.println("Exit!");
//                    closeConnection(con);
//                    return;
//
//                default:
//                    System.out.println("Invalid, try again!");
//            }
//        }
//    }
//    private static void closeConnection(Connection con) {
//        try {
//            if (con != null && !con.isClosed()) {
//            	con.close();
//            }
//        } 
//        catch (SQLException ignored) {}
//    }
//
//}


package main;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
import factory.AppFactory;
import model.User;

public class Main {

    public static void main(String[] args) throws Exception {

        AppFactory.init();
        var authController      = AppFactory.getAuthController();   // get to knowabout this var ok
        
        var dashboardController   = AppFactory.getDashboardController();
        var scanner             = AppFactory.getScanner();

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1) Authentication");
            System.out.println("0) Exit");
            System.out.print("Select option: ");
            String choice = scanner.nextLine().trim();


            switch (choice) {

                case "1": {
                    Optional<User> loggedUser = authController.showAuthMenu();
                    if (loggedUser.isPresent()) {
                        dashboardController.showDashboard(loggedUser.get());
                    }
                    break;
                }

                case "0":
                    System.out.println("Exit!");
//                    closeConnection(con);
                    return;

                default:
                    System.out.println("Invalid, try again!");
            }
        }
    }
    private static void closeConnection(Connection con) {
        try {
            if (con != null && !con.isClosed()) {
            	con.close();
            }
        } 
        catch (SQLException ignored) {}
    }

}

