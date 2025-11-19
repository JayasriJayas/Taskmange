package controller;

import model.User;
import model.Organization;
import service.UserService;
import validator.UserValidator;
import service.OrganizationService;
import view.RegistrationView;

import java.sql.SQLException;
import enums.Role;

public class RegistrationController {

    private final UserService userService;
    private final OrganizationService orgService;
    private final RegistrationView regView;
    private final UserValidator userValidator = new UserValidator();

    public RegistrationController(UserService userService, OrganizationService orgService, RegistrationView regView) {
        this.userService = userService;
        this.orgService = orgService;
        this.regView = regView;
    }

    public void showRegistrationMenu() {
        while (true) {
            regView.showMenu();
            String choice = regView.promptOption();

            switch (choice) {
                case "1":  
                    handleNormalUserRegistration();
                    break;
                case "2":
                    handleOrganizationRegistration();
                    break;
                case "0":
                    regView.showExit();
                    return;
                default:
                    regView.showInvalidOption();
            }
        }
    }

    private void handleNormalUserRegistration() {
        try {
            regView.showMessage("\n--- NORMAL USER REGISTRATION ---");
            
            String username = regView.promptUsername();
            String email = regView.promptEmail();
            String password = regView.promptPassword();
            
            userValidator.validateNewUser(username, email, password);
            String hashed = userValidator.hashPassword(password);

            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPasswordHash(hashed);
            user.setRole(Role.USER);   

            user.setOrganizationId(0);
            user.setCreatedBy(null);

            boolean ok = userService.register(null, username,email,hashed,Role.USER,0);
            if (ok) {
                regView.showRegisterSuccess();
            } 
            else {
                regView.showError("Registration failed! User may already exist.");
            }
        } 
        catch (SQLException e) {
            regView.showError("Database error: " + e.getMessage());
        }
    }

    private void handleOrganizationRegistration() {
        try {
            regView.showMessage("\n--- ORGANIZATION REGISTRATION ---");

            String orgName = regView.promptOrganizationName().trim();
            String orgEmail = regView.promptOrganizationEmail().trim();
            String orgDesc = regView.promptOrganizationDescription().trim();

            if (orgName.isEmpty() || orgEmail.isEmpty()) {
                regView.showError("Organization name and email cannot be empty");
                return;
            }

            Organization org = new Organization(orgName, orgEmail, orgDesc);
            Organization createdOrg = orgService.createOrganization(org);

            if (createdOrg == null) {
                regView.showError("Organization already exists or failed to create.");
                return;
            }

            regView.showMessage("\nNow create the initial Global Admin account for this organization:");

            boolean done = false;
            while (!done) {
                String adminUsername = regView.promptUsername().trim();
                String adminEmail = regView.promptEmail().trim();
                String adminPassword = regView.promptPassword().trim();

                if (adminUsername.isEmpty() || adminEmail.isEmpty() || adminPassword.isEmpty()) {
                    regView.showError("Fields cannot be empty");
                    continue;
                }
                	
                boolean ok = userService.register(null, adminUsername, adminEmail, adminPassword,Role.GLOBAL_ADMIN,createdOrg.getId());
                if (ok) {
                    regView.showRegisterSuccess();
                    done = true;
                } 
                else {
                    regView.showError("Global Admin registration failed!");
                }
            }

        } 
        catch (SQLException e) {
            regView.showError("Database error: " + e.getMessage());
        }
        catch(IllegalArgumentException e) {
        	regView.showError("Database error: "+ e.getMessage());
        }
    }
}
