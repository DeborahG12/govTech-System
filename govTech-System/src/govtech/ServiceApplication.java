package govtech;

import java.io.Serializable;
import java.time.LocalDate;
import govtech.exceptions.InvalidStatusTransitionException;

public class ServiceApplication implements Serializable {
    private static final long serialVersionUID = 1L;
    
    public enum Status {
        PENDING, APPROVED, REJECTED
    }

    private String applicationId; // Unique ID
    private Citizen citizen;
    private GovernmentService service;
    private Status status;
    private LocalDate applicationDate;

    public ServiceApplication(String applicationId, Citizen citizen, GovernmentService service) {
        this.applicationId = applicationId;
        this.citizen = citizen;
        this.service = service;
        this.status = Status.PENDING; // Default status
        this.applicationDate = LocalDate.now();
    }

    public String getApplicationId() {
        return applicationId;
    }

    public Citizen getCitizen() {
        return citizen;
    }

    public GovernmentService getService() {
        return service;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    // Status Management Methods
    public void approve() throws InvalidStatusTransitionException {
        if (this.status != Status.PENDING) {
            throw new InvalidStatusTransitionException("Cannot approve application " + applicationId + ". Current status: " + status);
        }
        this.status = Status.APPROVED;
    }

    public void reject() throws InvalidStatusTransitionException {
        if (this.status != Status.PENDING) {
            throw new InvalidStatusTransitionException("Cannot reject application " + applicationId + ". Current status: " + status);
        }
        this.status = Status.REJECTED;
    }

    @Override
    public String toString() {
        return String.format("AppID: %s | Citizen: %s | Service: %s | Status: %s | Date: %s",
                applicationId, citizen.getName(), service.getServiceName(), status, applicationDate);
    }
}
