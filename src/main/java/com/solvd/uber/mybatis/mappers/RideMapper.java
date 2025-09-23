package com.solvd.uber.mybatis.mappers;

import com.solvd.uber.models.Ride;
import java.util.List;

public interface RideMapper {
    Ride selectById(long id);
    List<Ride> selectAll();
    void insert(Ride r);
    void update(Ride r);
    void delete(long id);

    List<Ride> selectByPassengerId(long passengerId);
    List<Ride> selectByDriverId(long driverPersonId);
    void acceptRide(long rideId, long driverPersonId);
    void completeRide(long rideId);
}