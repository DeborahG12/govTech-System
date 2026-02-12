package govtech;

import govtech.exceptions.ApplicationNotFoundException;
import govtech.exceptions.InvalidStatusTransitionException;
import java.util.Scanner;
import java.io.Serializable; // Needed if we serialize services

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GovernmentSystemManager manager = new GovernmentSystemManager();

    public static void main(String[] args) {
        System.out.println("Welcome to the Digital Government Service Management System");

        while (true) {
            printMenu();
            int choice = getUserChoice();

            switch (choice) {
                case 1:
                    applyForService();
                    break;
                case 2:
                    approveApplication();
                    break;
                case 3:
                    searchApplication();
                    break;
                case 4:
                    manager.displayAllApplications();
                    break;
                case 5:
                    manager.generateRevenueReport();
                    break;
                case 6:
                    System.out.println("Exiting system. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. Apply for a Service");
        System.out.println("2. Approve Application");
        System.out.println("3. Search Application");
        System.out.println("4. Display All Applications");
        System.out.println("5. Generate Revenue Report");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getUserChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void applyForService() {
        System.out.println("\n--- Service Application ---");
        System.out.print("Enter Citizen Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Citizen ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Citizen Email: ");
        String email = scanner.nextLine();

        Citizen citizen = new Citizen(id, name, email);

        System.out.println("Available Services:");
        System.out.println("1. Birth Certificate");
        System.out.println("2. Driving Test");
        System.out.print("Select Service (1 or 2): ");
        int serviceChoice = getUserChoice();

        GovernmentService service = null;
        if (serviceChoice == 1) {
            service = new BirthCertificateService();
        } else if (serviceChoice == 2) {
            service = new DrivingTestService();
        } else {
            System.out.println("Invalid service selection.");
            return;
        }

        String appId = "APP-" + System.currentTimeMillis(); // Simple unique ID
        ServiceApplication app = new ServiceApplication(appId, citizen, service);
        manager.addApplication(app);
    }

    private static void approveApplication() {
        System.out.print("\nEnter Application ID to Approve: ");
        String appId = scanner.nextLine();
        try {
            manager.approveApplication(appId);
        } catch (ApplicationNotFoundException | InvalidStatusTransitionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchApplication() {
        System.out.print("\nEnter Application ID to Search: ");
        String appId = scanner.nextLine();
        try {
            ServiceApplication app = manager.searchApplication(appId);
            System.out.println("Found: " + app);
        } catch (ApplicationNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
