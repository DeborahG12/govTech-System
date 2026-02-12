package govtech;

import java.io.Serializable;

public abstract class GovernmentService implements Serializable {
    private static final long serialVersionUID = 1L;
    private String serviceName;
    private double serviceFee;

    public GovernmentService(String serviceName, double serviceFee) {
        this.serviceName = serviceName;
        this.serviceFee = serviceFee;
    }

    public String getServiceName() {
        return serviceName;
    }

    public double getServiceFee() {
        return serviceFee;
    }

    @Override
    public String toString() {
        return "Service: " + serviceName + " (Fee: $" + serviceFee + ")";
    }
}
