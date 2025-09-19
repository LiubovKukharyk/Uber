
package com.solvd.uber.services;

import com.solvd.uber.dao.IVehicleDAO;
import com.solvd.uber.models.Vehicle;
import com.solvd.uber.services.interfaces.IFindCarService;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class FindCarService implements IFindCarService {

    private final IVehicleDAO vehicleDAO;

    public FindCarService(IVehicleDAO vehicleDAO) {
        this.vehicleDAO = Objects.requireNonNull(vehicleDAO);
    }

    public List<Vehicle> findByDriver(long ownerPersonId) {
        if (ownerPersonId <= 0) return Collections.emptyList();
        return vehicleDAO.findByOwnerId(ownerPersonId);
    }

    public List<Vehicle> findByBrandModel(String brand, String model) {
        String b = (brand == null || brand.isBlank()) ? null : brand.trim();
        String m = (model == null || model.isBlank()) ? null : model.trim();
        if (b == null && m == null) return Collections.emptyList();
        return vehicleDAO.findByBrandModel(b, m);
    }
}
