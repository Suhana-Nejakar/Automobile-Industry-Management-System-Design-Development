package factory;

import model.Vehicle;

public class VehicleFactory {

    public static Vehicle createVehicle(int id, String brand, String model, String type, double price) {
        return new Vehicle(id, brand, model, type, price, "AVAILABLE");
    }
}