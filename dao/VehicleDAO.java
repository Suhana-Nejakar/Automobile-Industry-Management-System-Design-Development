package dao;

import model.Vehicle;
import java.util.ArrayList;

public class VehicleDAO {
    private static VehicleDAO instance;
    private ArrayList<Vehicle> vehicles = new ArrayList<>();

    private VehicleDAO() {}

    public static VehicleDAO getInstance() {
        if (instance == null) {
            instance = new VehicleDAO();
        }
        return instance;
    }

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public ArrayList<Vehicle> getAllVehicles() {
        return vehicles;
    }

    public Vehicle findVehicleById(int vehicleId) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVehicleId() == vehicleId) {
                return vehicle;
            }
        }
        return null;
    }

    public void deleteVehicle(int vehicleId) {
        vehicles.removeIf(vehicle -> vehicle.getVehicleId() == vehicleId);
    }
}