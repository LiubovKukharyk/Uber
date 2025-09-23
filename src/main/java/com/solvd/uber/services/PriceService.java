package com.solvd.uber.services;

import com.solvd.uber.exceptions.ValidationException;
import com.solvd.uber.models.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class PriceService {
    private static final BigDecimal BASE = bd(30);
    private static final BigDecimal PER_KM = bd(10);

    public BigDecimal calculateFare(Service service, double distanceKm) throws ValidationException {
        if (distanceKm < 0) throw new ValidationException("distanceKm must be >= 0");
        BigDecimal multiplier = serviceMultiplier(service);
        BigDecimal fare = BASE.add(bd(distanceKm).multiply(PER_KM)).multiply(multiplier);
        return fare.setScale(2, RoundingMode.HALF_UP);
    }

    private BigDecimal serviceMultiplier(Service s) {
        if (s == null || s.getOptionName() == null) return bd(1.0);
        switch (s.getOptionName().trim().toLowerCase()) {
            case "comfort": return bd(1.2);
            case "business": return bd(1.6);
            case "xl":
            case "van": return bd(1.4);
            default: return bd(1.0);
        }
    }

    private static BigDecimal bd(double v) {
        return BigDecimal.valueOf(v).setScale(2, RoundingMode.HALF_UP);
    }
}
