package com.solvd.uber.mybatis.mappers;

import com.solvd.uber.models.Vehicle;
import java.util.List;

public interface VehicleMapper {
    Vehicle selectById(long id);
    List<Vehicle> selectAll();
    void insert(Vehicle v);
    void update(Vehicle v);
    void delete(long id);

    List<Vehicle> findByOwnerId(long ownerPersonId);
    List<Vehicle> findByBrandModel(String brand, String model);
}