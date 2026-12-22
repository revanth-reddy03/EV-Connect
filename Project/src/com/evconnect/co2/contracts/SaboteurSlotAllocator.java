package com.evconnect.co2.contracts;

import com.evconnect.co1.domain.ChargerPoint;
import com.evconnect.co1.domain.ChargingStation;
import java.util.Optional;

/**
 * CO-2: Intentionally defective implementation (saboteur) that violates
 * the postcondition by forgetting to mark the allocated charger as unavailable.
 */
public class SaboteurSlotAllocator implements SlotAllocator {
    @Override
    public Optional<ChargerPoint> allocate(ChargingStation station, ConnectorType requiredConnector) {
        if (station == null || requiredConnector == null) {
            throw new IllegalArgumentException("Station and connector must not be null");
        }
        for (ChargerPoint cp : station.getChargers()) {
            if (cp.isAvailable() && cp.getConnectorType().equals(requiredConnector)) {
                // VIOLATION: cp.setAvailable(false) omitted!
                return Optional.of(cp);
            }
        }
        return Optional.empty();
    }
}
