
package com.solvd.uber.services.interfaces;

import com.solvd.uber.models.Vehicle;
import java.util.List;

public interface IFindCarService {
    List<Vehicle> findByDriver(long ownerPersonId);
    List<Vehicle> findByBrandModel(String brand, String model);
}
