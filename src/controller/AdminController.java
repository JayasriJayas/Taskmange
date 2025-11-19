package controller;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.User;
import service.UserService;
import validator.FormatValidator;
import view.AdminView;
import view.DashboardView;

public class AdminController {

    private final UserService userService;
    private final DashboardView view;
    private final AdminView adminView;
    private final Scanner sc;

    public AdminController(UserService userService, DashboardView view, AdminView adminView, Scanner sc) {
        this.userService = userService;
        this.view = view;
		this.adminView = adminView;
        this.sc = sc;
    }

    public void showMenu(User loggedInUser) throws SQLException {

        while (true) {

            if (loggedInUser.isGlobalAdmin()) {
            	view.showAdminMenuGlobal();
            }
            else if (loggedInUser.isAdmin()) {
            	view.showAdminMenuLocal();
            }
            else {
            	view.showUserMenu();
            }

            String choice = sc.nextLine().trim();

            switch (choice) {

                case "2":
                    if (loggedInUser.isGlobalAdmin()) {
                    	createAdmin(loggedInUser);
                    }
                    else if (loggedInUser.isAdmin()) {
                    	createUser(loggedInUser);
                    }
                    break;

                case "3":
                    if (loggedInUser.isGlobalAdmin()) {
                    	createUser(loggedInUser);
                    }
                    else if (loggedInUser.isAdmin()) {
                    	listUsersInOrg(loggedInUser);
                    }
                    break;

                case "4":
                    if (loggedInUser.isGlobalAdmin()) {
                    	listAllUsers(loggedInUser);
                    }
                    else if (loggedInUser.isAdmin()) {
                    		deleteUserInOrg(loggedInUser);
                    }
                    break;

                case "5":
                    if (loggedInUser.isGlobalAdmin()) {
                    	deleteAnyUser();
                    }
                    break;

                case "0":
                    return;
                    
                default: System.out.println("Invalid option!");
            }
        }
    }

//    public void createAdmin(User creator) throws SQLException {
//    	if (!creator.isGlobalAdmin()) {
//            view.showError("Only Global Admins can create Admin users.");
//            return;
//        }
//        String name = adminView.promptUsername();
//        String email = adminView.promptEmail();
//        String password;
//        while(true) {
//        	password = adminView.promptPassword();
//        	if(password.length() > 6) {
//        		break;
//        	}
//        	else {
//        		view.showError("Password must be atleast 6 characters.Please try again!");
//        	}
//        }
//        Integer orgId = adminView.promptOrgId();
//        if(orgId == null) {
//        	view.showError("Cannot create admin without organization id");
//        }
//        
//        boolean ok;
//        try {
//            ok = userService.createAdmin(creator, name, email, password, orgId);
//            view.showAdminResult(ok);
//        } 
//        catch (IllegalArgumentException e) {
//            view.showError(e.getMessage());
//        }
//    }
    public void createAdmin(User creator) throws SQLException {

        if (!creator.isGlobalAdmin()) {
            view.showError("Only Global Admins can create Admin users.");
            return;
        }

        FormatValidator validator = new FormatValidator();

        String name = adminView.promptUsername();
        String email;
        while (true) {
            email = adminView.promptEmail();
            if (validator.isValidEmail(email)) {
                break;
            } else {
                view.showError("Invalid email format! Please try again.");
            }
        }
        String password;
        while (true) {
            password = adminView.promptPassword();
            if (validator.isStrongPassword(password)) {
                break;
            } else {
                view.showError("Password must be at least 6 characters and contain uppercase, lowercase, digit, and special character.");
            }
        }

        Integer orgId = adminView.promptOrgId();
        if (orgId == null) {
            view.showError("Cannot create admin without organization id");
            return;
        }

        try {
            boolean ok = userService.createAdmin(creator, name, email, password, orgId);
            view.showAdminResult(ok);
        } catch (IllegalArgumentException e) {
            view.showError(e.getMessage());
        }
    }


//    public void createUser(User creator) throws SQLException{
//    	try {
//        String name = adminView.promptUsername();
//        String email = adminView.promptEmail();
//        String password = adminView.promptPassword();
//        Integer orgId = adminView.promptOrgId();
//        if(creator.isAdmin()) {
//        	orgId = creator.getOrganizationId();
//        }
//        else if(creator.isGlobalAdmin()) {
//        	orgId = adminView.promptOrgId();
//        }
//        boolean ok = userService.createUser(creator, name, email, password,orgId);
//        view.showUserResult(ok);
//    	}
//    	catch(NumberFormatException e) {
//    		System.out.println("Invalid input.Please enter a valid integer.");
//    	}
//    }
    public void createUser(User creator) throws SQLException {

        FormatValidator validator = new FormatValidator();
        try {
            String name = adminView.promptUsername();
            String email;
            while (true) {
                email = adminView.promptEmail();
                if (validator.isValidEmail(email)) {
                    break;
                } else {
                    view.showError("Invalid email format! Please try again.");
                }
            }
            String password;
            while (true) {
                password = adminView.promptPassword();
                if (validator.isStrongPassword(password)) {
                    break;
                } else {
                    view.showError("Password must be at least 6 characters and contain uppercase, lowercase, digit, and special character.");
                }
            }
            Integer orgId;
            if (creator.isAdmin()) {
                orgId = creator.getOrganizationId();
            } else if (creator.isGlobalAdmin()) {
                orgId = adminView.promptOrgId();
            } else {
                view.showError("Unauthorized to create user.");
                return;
            }

            boolean ok = userService.createUser(creator, name, email, password, orgId);
            view.showUserResult(ok);

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        }
    }


    public void listAllUsers(User currentUser) throws SQLException {
    	try {
            List<User> users = userService.listAllUsers(currentUser);
            view.showUserList(users);
    	}
    	catch(SQLException e) {
            System.out.println("Error: " + e.getMessage());
    	}
    }

    public void listUsersCreatedBy(User admin) throws SQLException {
        List<User> users = userService.getUsersCreatedBy(admin);
        view.showUserList(users);
    }
    
    public void listUsersInOrg(User admin) throws SQLException {
       List<User> users = userService.getUsersByOrganization(admin.getOrganizationId(),admin.getUserId());
       view.showUserList(users);
    }

    public void deleteAnyUser() throws SQLException {
        String email = adminView.promptDeleteEmail();
        boolean ok = userService.deleteUserByEmail(email);
        view.showDeleteResult(ok);
    }

    public void deleteUserInOrg(User admin) throws SQLException {
        int id = adminView.getUserId();
        boolean ok = userService.deleteUserInOrg(id, admin.getOrganizationId());
        view.showDeleteResult(ok);
    }
}
