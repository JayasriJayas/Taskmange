//$Id$
package factory;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import util.DBConnection;

import repository.UserRepository;
import repository.WorkspaceRepository;
import repository.ProjectRepository;
import repository.TaskRepository;
import repository.OrganizationRepository;

import service.UserService;
import service.WorkspaceService;
import service.ProjectService;
import service.TaskService;
import service.OrganizationService;

import validator.UserValidator;
import validator.ProjectValidator;
import validator.TaskValidator;
import validator.WorkspaceValidator;
import controller.AdminController;
import controller.AuthController;
import controller.DashboardController;
import controller.WorkspaceController;
import controller.ProjectController;
import controller.TaskController;
import view.AdminView;
import view.AuthView;
import view.DashboardView;
import view.ProjectView;
import view.RegistrationView;
import view.TaskView;
import view.WorkspaceView;

public class AppFactory {

    private static Connection connection;
    private static Scanner scanner;

    private static UserRepository userRepo;
    private static WorkspaceRepository wsRepo;
    private static ProjectRepository projectRepo;
    private static TaskRepository taskRepo;
    private static OrganizationRepository orgRepo;


    private static UserValidator userValidator;
    private static WorkspaceValidator workspaceValidator;
    private static ProjectValidator projectValidator;
    private static TaskValidator taskValidator;

  
    private static UserService userService;
    private static WorkspaceService workspaceService;
    private static ProjectService projectService;
    private static TaskService taskService;
    private static OrganizationService orgService;


    private static AuthView authView;
    private static WorkspaceView workspaceView;
    private static ProjectView projectView;
    private static TaskView taskView;
    private static DashboardView dashboardView;
    private static RegistrationView regView;
    private static AdminView adminView;

 
    private static AuthController authController;
    private static WorkspaceController workspaceController;
    private static ProjectController projectController;
    private static TaskController taskController;
    private static DashboardController dashboardController;
    private static AdminController adminController;
    
   
 
   // If needed (based on your constructor)



    public static void init() throws SQLException {

        if (scanner == null) {
            scanner = new Scanner(System.in);
        }

        if (connection == null) {
            connection = DBConnection.getConnection();
        }

       
        userRepo     = new UserRepository(connection);
        wsRepo       = new WorkspaceRepository(connection);
        projectRepo  = new ProjectRepository(connection);
        taskRepo     = new TaskRepository(connection);
        orgRepo      = new OrganizationRepository();

      
        userValidator = new UserValidator();
        workspaceValidator = new WorkspaceValidator();
        projectValidator = new ProjectValidator();
        taskValidator = new TaskValidator();

        userService = new UserService(userRepo, userValidator);
        workspaceService = new WorkspaceService(wsRepo, workspaceValidator);
        projectService = new ProjectService(projectRepo, wsRepo, projectValidator);
        taskService = new TaskService(taskRepo, taskValidator);
        orgService = new OrganizationService(orgRepo);

       
        authView = new AuthView(scanner);
        workspaceView = new WorkspaceView();
        projectView = new ProjectView();
        taskView = new TaskView();
        dashboardView = new DashboardView();
        adminView = new AdminView();
        regView = new RegistrationView(scanner);

        authController      = new AuthController(userService, orgService, authView, regView);
        workspaceController = new WorkspaceController(workspaceService, workspaceView, scanner);
        projectController   = new ProjectController(projectService, projectView, scanner);
        taskController      = new TaskController(taskService, taskView, scanner);
        dashboardController = new DashboardController(dashboardView,scanner,workspaceController, projectController,taskController,adminController);
        adminController = new AdminController(userService, dashboardView, adminView, scanner);

    }

    public static AuthController getAuthController() {
        return authController;
    }

    public static WorkspaceController getWorkspaceController() {
        return workspaceController;
    }

    public static ProjectController getProjectController() {
        return projectController;
    }

    public static TaskController getTaskController() {
        return taskController;
    }
    public static DashboardController getDashboardController() {
        return dashboardController;
    }
    public static AdminController getAdminController() {
        return adminController;
    }


    public static Scanner getScanner() {
        return scanner;
    }

    public static Connection getConnection() {
        return connection;
    }
}

