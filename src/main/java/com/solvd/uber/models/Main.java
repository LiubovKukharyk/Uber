package com.solvd.uber.models;

import com.solvd.uber.dao.mysqlimpl.RideDAO;
import com.solvd.uber.parsing.RideExporter;
import com.solvd.uber.parsing.RideJsonExporter;
import jakarta.xml.bind.JAXBException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws JAXBException {
        RideDAO rideDAO = new RideDAO();
        List<Ride> rides = rideDAO.getAll();

        System.out.println("Rides count: " + rides.size());
        rides.forEach(r -> {
            System.out.println("Ride id: " + r.getId() +
                    ", Passenger: " + r.getPassenger().getFirstName() + " " + r.getPassenger().getLastName() +
                    ", Driver: " + r.getDriver().getFirstName() + " " + r.getDriver().getLastName() +
                    ", Service: " + r.getService().getOptionName() +
                    ", Promo code: " + (r.getPromo() != null ? r.getPromo().getCode() : "NULL") +
                    ", Discount %: " + (r.getPromo() != null && r.getPromo().getDiscountPercent() != null ? r.getPromo().getDiscountPercent() : "NULL") +
                    ", Discount amount: " + (r.getPromo() != null && r.getPromo().getDiscountAmount() != null ? r.getPromo().getDiscountAmount() : "NULL")
            );
        });

        
        RideExporter.exportRides(rides);

        
        RideJsonExporter.toJson(rides, "rides.json");
    }
}
