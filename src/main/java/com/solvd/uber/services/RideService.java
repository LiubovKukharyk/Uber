
package com.solvd.uber.services;

import com.solvd.uber.dao.IRideDAO;
import com.solvd.uber.enums.RideStatus;
import com.solvd.uber.models.Ride;
import com.solvd.uber.services.interfaces.IRideService;
import java.util.Objects;

public class RideService implements IRideService {

    private final IRideDAO<Ride> rideDAO;

    public RideService(IRideDAO<Ride> rideDAO) {
        this.rideDAO = Objects.requireNonNull(rideDAO);
    }

    @Override
    public Ride requestRide(Ride ride) {
        if (ride == null) return null;
        ride.setStatus(RideStatus.REQUESTED);
        ride.setStartTime(null);
        ride.setEndTime(null);
        rideDAO.insert(ride);
        return ride;
    }

    @Override
    public void acceptRide(long rideId, long driverPersonId) {
        
        rideDAO.acceptRide(rideId, driverPersonId);
    }

    @Override
    public void completeRide(long rideId) {
        rideDAO.completeRide(rideId);
    }
}
