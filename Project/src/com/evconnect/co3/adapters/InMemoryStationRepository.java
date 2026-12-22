package com.evconnect.co3.adapters;

import com.evconnect.co1.domain.ChargingStation;
import com.evconnect.co3.ports.StationRepository;
import java.util.*;

public class InMemoryStationRepository implements StationRepository {
    private final Map<String, ChargingStation> store = new HashMap<>();

    @Override
    public void save(ChargingStation station) {
        store.put(station.getStationId(), station);
    }

    @Override
    public Optional<ChargingStation> findById(String stationId) {
        return Optional.ofNullable(store.get(stationId));
    }

    @Override
    public List<ChargingStation> findAll() {
        return new ArrayList<>(store.values());
    }
}
