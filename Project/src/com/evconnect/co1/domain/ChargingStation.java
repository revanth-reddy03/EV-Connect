package com.evconnect.co1.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * CO-1: Aggregate root representing an EV charging station.
 */
public class ChargingStation {
    private final String stationId;
    private final String name;
    private final String location;
    private final Money ratePerHour;
    private final List<ChargerPoint> chargers = new ArrayList<>();

    public ChargingStation(String stationId, String name, String location, Money ratePerHour) {
        this.stationId = Objects.requireNonNull(stationId, "Station ID required");
        this.name = Objects.requireNonNull(name, "Station name required");
        this.location = Objects.requireNonNull(location, "Location required");
        this.ratePerHour = Objects.requireNonNull(ratePerHour, "Rate per hour required");
    }

    public void addCharger(ChargerPoint charger) {
        Objects.requireNonNull(charger, "Charger cannot be null");
        chargers.add(charger);
    }

    public String getStationId() { return stationId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public Money getRatePerHour() { return ratePerHour; }
    public List<ChargerPoint> getChargers() { return Collections.unmodifiableList(chargers); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ChargingStation that)) return false;
        return stationId.equals(that.stationId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(stationId);
    }
}
