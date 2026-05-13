import service.VehicleService;
import service.CustomerService;
import service.ServiceRecordService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        VehicleService vehicleService = new VehicleService();
        CustomerService customerService = new CustomerService();
        ServiceRecordService serviceRecordService = new ServiceRecordService();

        while (true) {
            System.out.println("\n===== Automobile Industry Management System =====");
            System.out.println("1. Add Vehicle");
            System.out.println("2. View Vehicles");
            System.out.println("3. Update Vehicle Status");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Register Customer");
            System.out.println("6. View Customers");
            System.out.println("7. Book Service");
            System.out.println("8. View Service Records");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Vehicle ID: ");
                        int vehicleId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Brand: ");
                        String brand = scanner.nextLine();

                        System.out.print("Model: ");
                        String model = scanner.nextLine();

                        System.out.print("Type: ");
                        String type = scanner.nextLine();

                        System.out.print("Price: ");
                        double price = scanner.nextDouble();

                        vehicleService.addVehicle(vehicleId, brand, model, type, price);
                        break;

                    case 2:
                        vehicleService.viewVehicles();
                        break;

                    case 3:
                        System.out.print("Vehicle ID: ");
                        int updateId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Status AVAILABLE/SOLD/SERVICE: ");
                        String status = scanner.nextLine();

                        vehicleService.updateVehicleStatus(updateId, status);
                        break;

                    case 4:
                        System.out.print("Vehicle ID: ");
                        int deleteId = scanner.nextInt();

                        vehicleService.deleteVehicle(deleteId);
                        break;

                    case 5:
                        System.out.print("Customer ID: ");
                        int customerId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Mobile: ");
                        String mobile = scanner.nextLine();

                        System.out.print("Email: ");
                        String email = scanner.nextLine();

                        System.out.print("Vehicle ID: ");
                        int ownedVehicleId = scanner.nextInt();

                        customerService.registerCustomer(customerId, name, mobile, email, ownedVehicleId);
                        break;

                    case 6:
                        customerService.viewCustomers();
                        break;

                    case 7:
                        System.out.print("Service ID: ");
                        int serviceId = scanner.nextInt();

                        System.out.print("Customer ID: ");
                        int serviceCustomerId = scanner.nextInt();

                        System.out.print("Vehicle ID: ");
                        int serviceVehicleId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Service Type: ");
                        String serviceType = scanner.nextLine();

                        System.out.print("Service Date: ");
                        String serviceDate = scanner.nextLine();

                        System.out.print("Cost: ");
                        double cost = scanner.nextDouble();

                        serviceRecordService.bookService(
                            serviceId,
                            serviceCustomerId,
                            serviceVehicleId,
                            serviceType,
                            serviceDate,
                            cost
                        );
                        break;

                    case 8:
                        serviceRecordService.viewServiceRecords();
                        break;

                    case 9:
                        System.out.println("Application closed.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }
}