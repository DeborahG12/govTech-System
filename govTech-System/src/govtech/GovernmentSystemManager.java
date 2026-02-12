package govtech;

import govtech.exceptions.ApplicationNotFoundException;
import govtech.exceptions.InvalidStatusTransitionException;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GovernmentSystemManager {
    private List<ServiceApplication> applications;
    private static final String DATA_FILE = "applications.dat"; // Using Object Serialization for simplicity as allowed
    private static final String REPORT_FILE = "revenue_report.txt";

    public GovernmentSystemManager() {
        this.applications = new ArrayList<>();
        loadApplications(); // Load data on startup
    }

    // 1. Add Application
    public void addApplication(ServiceApplication app) {
        applications.add(app);
        System.out.println("Application submitted successfully: " + app.getApplicationId());
        saveApplications(); // Auto-save
    }

    // 2. Search Application
    public ServiceApplication searchApplication(String appId) throws ApplicationNotFoundException {
        return applications.stream()
                .filter(app -> app.getApplicationId().equalsIgnoreCase(appId))
                .findFirst()
                .orElseThrow(() -> new ApplicationNotFoundException("Application with ID " + appId + " not found."));
    }

    // 3. Approve Application
    public void approveApplication(String appId) throws ApplicationNotFoundException, InvalidStatusTransitionException {
        ServiceApplication app = searchApplication(appId);
        app.approve();
        System.out.println("Application " + appId + " has been APPROVED.");
        saveApplications(); // Update file
    }

    // 4. Display All Applications
    public void displayAllApplications() {
        if (applications.isEmpty()) {
            System.out.println("No applications found.");
        } else {
            System.out.println("\n--- All Service Applications ---");
            applications.forEach(System.out::println);
        }
    }

    // File Persistence: Save
    private void saveApplications() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(applications);
            // System.out.println("Data saved."); // Optional logging
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    // File Persistence: Load
    @SuppressWarnings("unchecked")
    private void loadApplications() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            applications = (List<ServiceApplication>) ois.readObject();
            System.out.println("Loaded " + applications.size() + " applications from file.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            // If file is corrupted, maybe start fresh or backup? For now, just log.
        }
    }

    // 5. Revenue Report
    public void generateRevenueReport() {
        // Filter approved applications
        List<ServiceApplication> approvedApps = applications.stream()
                .filter(app -> app.getStatus() == ServiceApplication.Status.APPROVED)
                .collect(Collectors.toList());

        double totalRevenue = approvedApps.stream()
                .mapToDouble(app -> app.getService().getServiceFee())
                .sum();

        // Group by Service Type
        Map<String, Double> revenueByService = approvedApps.stream()
                .collect(Collectors.groupingBy(
                        app -> app.getService().getServiceName(),
                        Collectors.summingDouble(app -> app.getService().getServiceFee())
                ));

        // Generate Report Content
        StringBuilder report = new StringBuilder();
        report.append("=== GOVERNMENT REVENUE REPORT ===\n");
        report.append("Total Approved Applications: ").append(approvedApps.size()).append("\n");
        report.append("Total Revenue: $").append(String.format("%.2f", totalRevenue)).append("\n\n");
        report.append("--- Revenue by Service ---\n");
        
        revenueByService.forEach((service, revenue) -> 
            report.append(String.format("%-25s: $%.2f%n", service, revenue))
        );

        // Write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(REPORT_FILE))) {
            writer.write(report.toString());
            System.out.println("\nRevenue report generated: " + REPORT_FILE);
            System.out.println(report); // Also print to console
        } catch (IOException e) {
            System.err.println("Error generating report: " + e.getMessage());
        }
    }
}
