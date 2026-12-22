package com.evconnect.co2.contracts;

import com.evconnect.co1.domain.ChargerPoint;
import com.evconnect.co1.domain.ChargingStation;
import java.util.Optional;

/**
 * CO-2: Design by Contract interface for allocating EV charging slots.
 *
 * Class Invariant:
 * - A charger point cannot be marked unavailable by two concurrent allocations.
 */
public interface SlotAllocator {

    /**
     * Allocates an available charger at the given station matching the requested connector type.
     *
     * Preconditions:
     * - station != null
     * - requiredConnector != null
     *
     * Postconditions:
     * - If present, the returned ChargerPoint belongs to the station.
     * - If present, the returned ChargerPoint matches requiredConnector.
     * - If present, the returned ChargerPoint is marked unavailable (isAvailable() == false).
     * - If empty, no charger's availability state was modified.
     *
     * @param station           the charging station to search
     * @param requiredConnector the connector type required by the EV
     * @return Optional containing the allocated ChargerPoint, or empty if none available
     * @throws IllegalArgumentException if station or requiredConnector is null
     */
    Optional<ChargerPoint> allocate(ChargingStation station, ConnectorType requiredConnector);
}
