package com.evconnect.co2.contracts;

import com.evconnect.co1.domain.ChargerPoint;
import com.evconnect.co1.domain.ChargingStation;
import java.util.Optional;

/**
 * CO-2: Valid implementation allocating the first matching available charger.
 */
public class FirstAvailableSlotAllocator implements SlotAllocator {
    @Override
    public Optional<ChargerPoint> allocate(ChargingStation station, ConnectorType requiredConnector) {
        if (station == null || requiredConnector == null) {
            throw new IllegalArgumentException("Station and connector must not be null");
        }
        for (ChargerPoint cp : station.getChargers()) {
            if (cp.isAvailable() && cp.getConnectorType().equals(requiredConnector)) {
                cp.setAvailable(false);
                return Optional.of(cp);
            }
        }
        return Optional.empty();
    }
}
