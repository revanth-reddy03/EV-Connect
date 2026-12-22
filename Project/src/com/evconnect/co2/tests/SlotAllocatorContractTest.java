package com.evconnect.co2.tests;

import com.evconnect.co1.domain.ChargerPoint;
import com.evconnect.co1.domain.ChargingStation;
import com.evconnect.co1.domain.Currency;
import com.evconnect.co1.domain.Money;
import com.evconnect.co2.contracts.*;
import java.util.List;
import java.util.Optional;

/**
 * CO-2: Reusable contract test suite executed against all SlotAllocator implementations,
 * including the SaboteurSlotAllocator to verify defect detection.
 */
public class SlotAllocatorContractTest {
    public static void main(String[] args) {
        List<SlotAllocator> implementations = List.of(
                new FirstAvailableSlotAllocator(),
                new FastestChargerSlotAllocator(),
                new SaboteurSlotAllocator()
        );

        for (SlotAllocator allocator : implementations) {
            String name = allocator.getClass().getSimpleName();
            try {
                verifyContract(allocator);
                System.out.println("[PASS] " + name + " satisfied all contract clauses.");
            } catch (AssertionError e) {
                System.out.println("[FAIL] " + name + " violated contract: " + e.getMessage());
            }
        }
    }

    private static void verifyContract(SlotAllocator allocator) {
        ChargingStation station = new ChargingStation(
                "ST-101", "KLH EV Hub", "Bowrampet, Hyderabad", Money.of("150.00", Currency.INR));
        station.addCharger(new ChargerPoint("CP-1", new ConnectorType.CCS2(), 60));
        station.addCharger(new ChargerPoint("CP-2", new ConnectorType.CCS2(), 120));

        // 1. Allocate valid connector
        Optional<ChargerPoint> allocated = allocator.allocate(station, new ConnectorType.CCS2());
        if (allocated.isEmpty()) {
            throw new AssertionError("Expected a charger to be allocated");
        }
        ChargerPoint cp = allocated.get();

        // 2. Postcondition: allocated charger must match connector
        if (!cp.getConnectorType().equals(new ConnectorType.CCS2())) {
            throw new AssertionError("Allocated charger connector mismatch");
        }

        // 3. Postcondition: allocated charger must be marked unavailable
        if (cp.isAvailable()) {
            throw new AssertionError("Postcondition violated: allocated charger is still marked available!");
        }

        // 4. Precondition check: null station must throw IllegalArgumentException
        boolean threw = false;
        try {
            allocator.allocate(null, new ConnectorType.CCS2());
        } catch (IllegalArgumentException ex) {
            threw = true;
        }
        if (!threw) {
            throw new AssertionError("Precondition violated: null station did not throw IllegalArgumentException");
        }
    }
}
