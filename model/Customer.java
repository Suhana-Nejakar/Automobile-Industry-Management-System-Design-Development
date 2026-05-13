package model;

public class Customer {
    private int customerId;
    private String name;
    private String mobile;
    private String email;
    private int vehicleId;

    public Customer(int customerId, String name, String mobile, String email, int vehicleId) {
        this.customerId = customerId;
        this.name = name;
        this.mobile = mobile;
        this.email = email;
        this.vehicleId = vehicleId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public void displayCustomer() {
        System.out.println(
            "Customer ID: " + customerId +
            ", Name: " + name +
            ", Mobile: " + mobile +
            ", Email: " + email +
            ", Vehicle ID: " + vehicleId
        );
    }
}