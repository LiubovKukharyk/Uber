
package com.solvd.uber.dao;

import com.solvd.uber.models.Vehicle;
import java.util.List;

public interface IVehicleDAO extends IBaseDAO<Vehicle> {
    List<Vehicle> findByOwnerId(long ownerPersonId);
    List<Vehicle> findByBrandModel(String brand, String model);
}
