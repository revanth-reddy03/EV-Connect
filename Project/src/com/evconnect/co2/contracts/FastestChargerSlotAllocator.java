package com.evconnect.co2.contracts;

import com.evconnect.co1.domain.ChargerPoint;
import com.evconnect.co1.domain.ChargingStation;
import java.util.Comparator;
import java.util.Optional;

/**
 * CO-2: Valid implementation allocating the highest-power available charger.
 */
public class FastestChargerSlotAllocator implements SlotAllocator {
    @Override
    public Optional<ChargerPoint> allocate(ChargingStation station, ConnectorType requiredConnector) {
        if (station == null || requiredConnector == null) {
            throw new IllegalArgumentException("Station and connector must not be null");
        }
        Optional<ChargerPoint> fastest = station.getChargers().stream()
                .filter(cp -> cp.isAvailable() && cp.getConnectorType().equals(requiredConnector))
                .max(Comparator.comparingInt(ChargerPoint::getPowerKw));
        fastest.ifPresent(cp -> cp.setAvailable(false));
        return fastest;
    }
}
