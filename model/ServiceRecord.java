package model;

public class ServiceRecord {
    private int serviceId;
    private int customerId;
    private int vehicleId;
    private String serviceType;
    private String serviceDate;
    private double cost;

    public ServiceRecord(int serviceId, int customerId, int vehicleId, String serviceType, String serviceDate, double cost) {
        this.serviceId = serviceId;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.serviceType = serviceType;
        this.serviceDate = serviceDate;
        this.cost = cost;
    }

    public void displayServiceRecord() {
        System.out.println(
            "Service ID: " + serviceId +
            ", Customer ID: " + customerId +
            ", Vehicle ID: " + vehicleId +
            ", Type: " + serviceType +
            ", Date: " + serviceDate +
            ", Cost: " + cost
        );
    }
}