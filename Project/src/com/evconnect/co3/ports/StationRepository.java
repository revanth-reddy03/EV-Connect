package com.evconnect.co3.ports;

import com.evconnect.co1.domain.ChargingStation;
import java.util.List;
import java.util.Optional;

/**
 * CO-3: Domain-level output port (Dependency Inversion Principle).
 */
public interface StationRepository {
    void save(ChargingStation station);
    Optional<ChargingStation> findById(String stationId);
    List<ChargingStation> findAll();
}
