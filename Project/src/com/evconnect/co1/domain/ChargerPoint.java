package com.evconnect.co1.domain;

import com.evconnect.co2.contracts.ConnectorType;
import java.util.Objects;

/**
 * CO-1: Entity inside the ChargingStation aggregate.
 */
public class ChargerPoint {
    private final String chargerId;
    private final ConnectorType connectorType;
    private final int powerKw;
    private boolean available;

    public ChargerPoint(String chargerId, ConnectorType connectorType, int powerKw) {
        this.chargerId = Objects.requireNonNull(chargerId, "Charger ID required");
        this.connectorType = Objects.requireNonNull(connectorType, "Connector type required");
        if (powerKw <= 0) {
            throw new IllegalArgumentException("Power kW must be positive");
        }
        this.powerKw = powerKw;
        this.available = true;
    }

    public String getChargerId() { return chargerId; }
    public ConnectorType getConnectorType() { return connectorType; }
    public int getPowerKw() { return powerKw; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ChargerPoint that)) return false;
        return chargerId.equals(that.chargerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chargerId);
    }
}
