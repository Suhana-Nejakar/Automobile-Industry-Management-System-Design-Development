package service;

import dao.VehicleDAO;
import factory.VehicleFactory;
import model.Vehicle;
import util.ValidationUtil;

public class VehicleService {
    private VehicleDAO vehicleDAO = VehicleDAO.getInstance();

    public void addVehicle(int id, String brand, String model, String type, double price) {
        ValidationUtil.validateText(brand, "Brand");
        ValidationUtil.validateText(model, "Model");
        ValidationUtil.validateText(type, "Type");
        ValidationUtil.validatePrice(price);

        Vehicle vehicle = VehicleFactory.createVehicle(id, brand, model, type, price);
        vehicleDAO.addVehicle(vehicle);

        System.out.println("Vehicle added successfully.");
    }

    public void viewVehicles() {
        if (vehicleDAO.getAllVehicles().isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        for (Vehicle vehicle : vehicleDAO.getAllVehicles()) {
            vehicle.displayVehicle();
        }
    }

    public void updateVehicleStatus(int vehicleId, String status) {
        Vehicle vehicle = vehicleDAO.findVehicleById(vehicleId);

        if (vehicle == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        vehicle.setStatus(status);
        System.out.println("Vehicle status updated.");
    }

    public void deleteVehicle(int vehicleId) {
        vehicleDAO.deleteVehicle(vehicleId);
        System.out.println("Vehicle deleted successfully.");
    }
}