package view;

import model.Organization;
import java.util.List;
import java.util.Scanner;

public class OrganizationView {

    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n--- ORGANIZATION MENU ---");
        System.out.println("1) Create Organization");
        System.out.println("2) Update Organization");
        System.out.println("3) Delete Organization");
        System.out.println("4) List All Organizations");
        System.out.println("0) Back");
        System.out.print("Choose an option: ");
    }

    public String promptOption() {
        return scanner.nextLine().trim();
    }

    public String promptName() {
        System.out.print("Enter Organization Name: ");
        return scanner.nextLine().trim();
    }

    public String promptDescription() {
        System.out.print("Enter Organization Description: ");
        return scanner.nextLine().trim();
    }

    public String promptEmail() {
        System.out.print("Enter Organization Email: ");
        return scanner.nextLine().trim();
    }

    public void showOrganizations(List<Organization> organizations) {
        if (organizations.isEmpty()) {
            System.out.println("No organizations available.");
            return;
        }
        System.out.println("\n--- Available Organizations ---");
        for (Organization o : organizations) {
            System.out.println("Name       : " + o.getName());
            System.out.println("Email      : " + o.getEmail());
            System.out.println("Description: " + o.getDescription());
            System.out.println("--------------------------------");
        }
    }

    public void showOrganization(Organization o) {
        System.out.println("\n--- Organization Details ---");
        System.out.println("Name       : " + o.getName());
        System.out.println("Email      : " + o.getEmail());
        System.out.println("Description: " + o.getDescription());
        System.out.println("-----------------------------");
    }

    public void showSuccess(String msg) {
        System.out.println("Success: " + msg);
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }

    public void showExit() {
        System.out.println("Returning to previous menu...");
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
