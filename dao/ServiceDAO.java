package dao;

import model.ServiceRecord;
import java.util.ArrayList;

public class ServiceDAO {
    private ArrayList<ServiceRecord> serviceRecords = new ArrayList<>();

    public void addServiceRecord(ServiceRecord serviceRecord) {
        serviceRecords.add(serviceRecord);
    }

    public ArrayList<ServiceRecord> getAllServiceRecords() {
        return serviceRecords;
    }
}