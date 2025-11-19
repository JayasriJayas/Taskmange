package view;

import java.util.List;

import enums.Role;
import model.User;

public class DashboardView {
	
	  public void showMainMenu(User user) {
	        System.out.println("\n----- DASHBOARD -----");
	        System.out.println("Logged in as: " + user.getUsername());
	        System.out.println("Role        : " + user.getRole());
	        System.out.println("Organization: " + user.getOrganizationId());
	        System.out.println("----------------------");

	        Role role = user.getRole();

	        switch (role) {

	            case GLOBAL_ADMIN:
	                showAdminMenuGlobal();
	                break;

	            case ADMIN:
	                showAdminMenuLocal();
	                break;

	            default:
	                showUserMenu();
	                break;
	        }
	    }

	 public void showAdminMenuGlobal() {
        System.out.println("\n1. Workspaces");
	    System.out.println("2. Create Admin");
	    System.out.println("3. Create User");
	    System.out.println("4. List All Users");
	    System.out.println("5. Delete Any User");
	    System.out.println("0. Back");
	    System.out.print("Choose: ");
	 }
	 
	 public void showAdminMenuLocal() {
        System.out.println("\n1. Workspaces");
	    System.out.println("2. Create User");
	    System.out.println("3. List Users In My Org");
	    System.out.println("4. Delete User In My Org");
	    System.out.println("0. Back");
	    System.out.print("Choose: ");
    }
	    
	public void showUserMenu() {
		System.out.println("\n1. Workspaces");
        System.out.println("2. View My Assigned Tasks");
	    System.out.println("0. Back");
	    System.out.print("Choose: ");
	}
	
	public void showAdminResult(boolean success) {
		if(success) {
		    System.out.println("Admin created Succesfully!");
		}
		else {
			System.out.println("Failed to create admin!");
		}
	}
	
	public void showUserResult(boolean success) {
		if(success) {
			System.out.println("User created Sucessfully!");
		}
		else {
			System.out.println("Failed to create user");
		}
	}
	
	public void showDeleteResult(boolean deleted) {
		if(deleted) {
			System.out.println("User deleted Sucessfully!");
		}
		else {
			System.out.println("Failed to delete User");
		}
	}
	
	public void showUserList(List<User> users) {
		System.out.println("\n----User List----");
		if(users == null || users.isEmpty()) {
			System.out.println("No users found.");
			return;
		}
		for(User u : users) {
			System.out.println("| Name: " + u.getUsername() + "| Email: " + u.getEmail() + "| Role: " + u.getRole());
		}
	}
	 
    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }
}
