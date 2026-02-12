package govtech;

import govtech.exceptions.ApplicationNotFoundException;
import govtech.exceptions.InvalidStatusTransitionException;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("Running Integration Tests...");
        GovernmentSystemManager manager = new GovernmentSystemManager();

        // 1. Create Citizen
        Citizen citizen = new Citizen("12345678", "John Doe", "john@example.com");

        // 2. Add Application
        ServiceApplication app = new ServiceApplication("TEST-APP-001", citizen, new BirthCertificateService());
        manager.addApplication(app);

        // 3. Search Application
        try {
            ServiceApplication found = manager.searchApplication("TEST-APP-001");
            System.out.println("Found: " + found.getApplicationId());
        } catch (ApplicationNotFoundException e) {
            System.err.println("Test Failed: Application not found.");
        }

        // 4. Approve Application
        try {
            manager.approveApplication("TEST-APP-001");
            System.out.println("Approved: TEST-APP-001");
        } catch (Exception e) {
            System.err.println("Test Failed: Approval error " + e.getMessage());
        }

        // 5. Generate Report
        manager.generateRevenueReport();
        System.out.println("Tests Completed.");
    }
}
