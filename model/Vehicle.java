package model;

public class Vehicle {
    private int vehicleId;
    private String brand;
    private String model;
    private String type;
    private double price;
    private String status;

    public Vehicle(int vehicleId, String brand, String model, String type, double price, String status) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.type = type;
        this.price = price;
        this.status = status;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayVehicle() {
        System.out.println(
            "ID: " + vehicleId +
            ", Brand: " + brand +
            ", Model: " + model +
            ", Type: " + type +
            ", Price: " + price +
            ", Status: " + status
        );
    }
}