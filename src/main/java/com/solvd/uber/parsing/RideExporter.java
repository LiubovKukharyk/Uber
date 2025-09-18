package com.solvd.uber.parsing;

import com.solvd.uber.dao.IRideDAO;
import com.solvd.uber.dao.mysqlimpl.RideDAO;
import com.solvd.uber.models.Ride;
import java.util.List;

public class RideExporter {
    public static void main(String[] args) {
        IRideDAO<Ride> rideDAO = new RideDAO();

        try {
            List<Ride> rides = rideDAO.getAll();  
            RideStaxWriter.writeRides(rides, "rides.xml");
            System.out.println("rides.xml is saved");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	public static void exportRides(List<Ride> rides) {
		// TODO Auto-generated method stub
		
	}
}
