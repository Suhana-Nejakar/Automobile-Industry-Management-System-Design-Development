package service;

import dao.ServiceDAO;
import model.ServiceRecord;
import util.ValidationUtil;

public class ServiceRecordService {
    private ServiceDAO serviceDAO = new ServiceDAO();

    public void bookService(int serviceId, int customerId, int vehicleId, String serviceType, String serviceDate, double cost) {
        ValidationUtil.validateText(serviceType, "Service type");
        ValidationUtil.validateText(serviceDate, "Service date");

        ServiceRecord record = new ServiceRecord(serviceId, customerId, vehicleId, serviceType, serviceDate, cost);
        serviceDAO.addServiceRecord(record);

        System.out.println("Service booked successfully.");
    }

    public void viewServiceRecords() {
        if (serviceDAO.getAllServiceRecords().isEmpty()) {
            System.out.println("No service records found.");
            return;
        }

        for (ServiceRecord record : serviceDAO.getAllServiceRecords()) {
            record.displayServiceRecord();
        }
    }
}