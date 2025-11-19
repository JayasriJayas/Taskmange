package view;

import model.User;

import java.util.List;
import java.util.Scanner;

public class AdminView {

    private final Scanner sc = new Scanner(System.in);

    public int showMenu() {
        System.out.println("\n=== ADMIN DASHBOARD ===");
        System.out.println("1) Create User");
        System.out.println("2) View Users in Organization");
        System.out.println("3) Delete Assigned User");
        System.out.println("0) Logout");
        System.out.print("Select option: ");
        return readInt();
    }

    public String promptUsername() {
        System.out.print("Enter username: ");
        return sc.nextLine().trim();
    }

    public String promptEmail() {
        System.out.print("Enter email: ");
        return sc.nextLine().trim();
    }

    public String promptPassword() {
        System.out.print("Enter password: ");
        return sc.nextLine().trim();
    }

    public String promptDeleteEmail() {
        System.out.print("Enter email of user to delete: ");
        return sc.nextLine().trim();
    }
    
    public Integer promptOrgId() {
    	while(true) {
    	    System.out.println("Enter Organization Id: ");
        	String input = sc.nextLine().trim();
    	    if(input.isEmpty()) {
    		    System.out.println("Organization Id is required for Admin users.");
    		    continue;
    	    }
    	    try {
                return Integer.parseInt(input);
            } 
    	    catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                return null;
            }
    	}
    }

    public void displayUserList(List<User> users) {
        System.out.println("\n--- USERS IN ORGANIZATION ---");

        for (User u : users) {
            System.out.println(" | Name: " + u.getUsername() + " | Email: " + u.getEmail() +
                    " | Role: " + u.getRole() + " | CreatedBy: " + u.getCreatedBy());
        }
    }

    public int getUserId() {
        System.out.print("Enter User ID: ");
        return Integer.parseInt(sc.nextLine());
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void showError(String err) {
        System.out.println("Error: " + err);
    }

    private int readInt() {
        try {
            return Integer.parseInt(sc.nextLine());
        } 
        catch (Exception e) {
            return -1;
        }
    }
}
