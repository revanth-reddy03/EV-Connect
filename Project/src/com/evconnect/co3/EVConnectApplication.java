package com.evconnect.co3;

import com.evconnect.co1.domain.*;
import com.evconnect.co2.contracts.*;
import com.evconnect.co3.adapters.*;
import com.evconnect.co3.patterns.*;
import com.evconnect.co3.ports.*;
import com.evconnect.co3.service.BookingService;

/**
 * CO-3: Composition Root for EVConnect.
 * Wires domain services with concrete adapters and executes an end-to-end booking flow.
 */
public class EVConnectApplication {
    public static void main(String[] args) {
        // 1. Infrastructure adapters
        StationRepository repository = new InMemoryStationRepository();
        NotificationPort notifier = new ConsoleNotificationAdapter();
        SlotAllocator allocator = new FastestChargerSlotAllocator();
        PaymentProcessor payment = new LoggingPaymentDecorator(new UPIPaymentProcessor());

        // 2. Seed sample charging station
        ChargingStation hyderabadHub = new ChargingStation(
                "ST-HYD-01",
                "KLH GreenCharge Hub",
                "Bowrampet, Hyderabad",
                Money.of("180.00", Currency.INR)
        );
        hyderabadHub.addCharger(new ChargerPoint("CP-A1", new ConnectorType.CCS2(), 60));
        hyderabadHub.addCharger(new ChargerPoint("CP-A2", new ConnectorType.CCS2(), 120));
        hyderabadHub.addCharger(new ChargerPoint("CP-B1", new ConnectorType.Type2AC(), 22));
        repository.save(hyderabadHub);

        // 3. Domain service
        BookingService bookingService = new BookingService(repository, allocator, payment, notifier);

        // 4. Execute booking with 10% off-peak discount strategy
        System.out.println("=== EVConnect Demo Execution ===");
        String bookingId = bookingService.bookSlot(
                "ST-HYD-01",
                "revanth.reddy@klh.edu.in",
                new ConnectorType.CCS2(),
                Quantity.of(2),
                DynamicPricingStrategy.offPeakDiscount(Percentage.ofPercent(10))
        );
        System.out.println("Successfully created booking: " + bookingId);
    }
}
