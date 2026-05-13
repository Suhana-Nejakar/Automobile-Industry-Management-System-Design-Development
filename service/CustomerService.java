package service;

import dao.CustomerDAO;
import model.Customer;
import util.ValidationUtil;

public class CustomerService {
    private CustomerDAO customerDAO = new CustomerDAO();

    public void registerCustomer(int id, String name, String mobile, String email, int vehicleId) {
        ValidationUtil.validateText(name, "Customer name");
        ValidationUtil.validateMobile(mobile);

        Customer customer = new Customer(id, name, mobile, email, vehicleId);
        customerDAO.addCustomer(customer);

        System.out.println("Customer registered successfully.");
    }

    public void viewCustomers() {
        if (customerDAO.getAllCustomers().isEmpty()) {
            System.out.println("No customers found.");
            return;
        }

        for (Customer customer : customerDAO.getAllCustomers()) {
            customer.displayCustomer();
        }
    }
}