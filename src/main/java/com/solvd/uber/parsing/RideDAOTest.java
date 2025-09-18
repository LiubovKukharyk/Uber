package com.solvd.uber.parsing;

import com.solvd.uber.models.Ride;
import com.solvd.uber.dao.mysqlimpl.RideDAO;
import com.solvd.uber.models.Person;
import com.solvd.uber.models.Promo;
import com.solvd.uber.models.Service;

import java.sql.Connection;
import java.util.List;

public class RideDAOTest {
    public static void main(String[] args) {
        RideDAO rideDAO = new RideDAO();

        try (Connection conn = rideDAO.getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("Connection to database is successful.");
            } else {
                System.out.println("Failed to connect to database.");
                return;
            }
        } catch (Exception e) {
            System.out.println("Exception while connecting to database:");
            e.printStackTrace();
            return;
        }

        try {
            List<Ride> rides = rideDAO.getAll();
            if (rides.isEmpty()) {
                System.out.println("No rides found in database.");
            } else {
                System.out.println("Rides found: " + rides.size());
                for (Ride ride : rides) {
                    System.out.println("-------------------------------------------------");
                    System.out.println("Ride ID: " + ride.getId());

                    Person passenger = ride.getPassenger();
                    if (passenger != null) {
                        System.out.println("Passenger: " + 
                            safe(passenger.getFirstName()) + " " + 
                            safe(passenger.getLastName()));
                    } else {
                        System.out.println("Passenger: NULL");
                    }

                    Person driver = ride.getDriver();
                    if (driver != null) {
                        System.out.println("Driver: " + 
                            safe(driver.getFirstName()) + " " + 
                            safe(driver.getLastName()));
                    } else {
                        System.out.println("Driver: NULL");
                    }

                    Service service = ride.getService();
                    if (service != null) {
                        System.out.println("Service ID: " + service.getId() +
                                           ", Option: " + safe(service.getOptionName()));
                    } else {
                        System.out.println("Service: NULL");
                    }

                    Promo promo = ride.getPromo();
                    if (promo != null) {
                        System.out.println("Promo ID: " + promo.getId() +
                                           ", Code: " + safe(promo.getCode()) +
                                           ", Voucher: " + promo.isVoucher() +
                                           ", Discount %: " + (promo.getDiscountPercent() != null ? promo.getDiscountPercent() : "NULL") +
                                           ", Discount amount: " + (promo.getDiscountAmount() != null ? promo.getDiscountAmount() : "NULL") +
                                           ", Valid until: " + (promo.getValidUntil() != null ? promo.getValidUntil() : "NULL") +
                                           ", Created at: " + (promo.getCreatedAt() != null ? promo.getCreatedAt() : "NULL"));
                    } else {
                        System.out.println("Promo: NULL");
                    }

                    System.out.println("Start time: " + (ride.getStartTime() != null ? ride.getStartTime() : "NULL"));
                    System.out.println("End time: " + (ride.getEndTime() != null ? ride.getEndTime() : "NULL"));
                    System.out.println("Status: " + (ride.getStatus() != null ? ride.getStatus() : "NULL"));
                }
            }
        } catch (Exception e) {
            System.out.println("Exception while fetching rides:");
            e.printStackTrace();
        }
    }

    private static String safe(String s) {
        return s != null ? s : "NULL";
    }
}
