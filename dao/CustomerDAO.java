package dao;

import model.Customer;
import java.util.ArrayList;

public class CustomerDAO {
    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public ArrayList<Customer> getAllCustomers() {
        return customers;
    }
}