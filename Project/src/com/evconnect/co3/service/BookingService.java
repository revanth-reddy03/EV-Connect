package com.evconnect.co3.service;

import com.evconnect.co1.domain.ChargerPoint;
import com.evconnect.co1.domain.ChargingStation;
import com.evconnect.co1.domain.Money;
import com.evconnect.co1.domain.Quantity;
import com.evconnect.co2.contracts.ConnectorType;
import com.evconnect.co2.contracts.PaymentProcessor;
import com.evconnect.co2.contracts.SlotAllocator;
import com.evconnect.co3.annotations.DomainService;
import com.evconnect.co3.patterns.DynamicPricingStrategy;
import com.evconnect.co3.ports.NotificationPort;
import com.evconnect.co3.ports.StationRepository;
import com.evconnect.co3.state.BookingState;

import java.util.UUID;

/**
 * CO-3: Core domain service wired via Dependency Inversion (depends only on ports/interfaces).
 */
@DomainService(responsibility = "Coordinates EV charging slot allocation, pricing, payment, and state transitions.")
public class BookingService {
    private final StationRepository stationRepository;
    private final SlotAllocator slotAllocator;
    private final PaymentProcessor paymentProcessor;
    private final NotificationPort notificationPort;

    public BookingService(
            StationRepository stationRepository,
            SlotAllocator slotAllocator,
            PaymentProcessor paymentProcessor,
            NotificationPort notificationPort) {
        this.stationRepository = stationRepository;
        this.slotAllocator = slotAllocator;
        this.paymentProcessor = paymentProcessor;
        this.notificationPort = notificationPort;
    }

    public String bookSlot(
            String stationId,
            String userEmail,
            ConnectorType connector,
            Quantity hours,
            DynamicPricingStrategy pricingStrategy) {
        ChargingStation station = stationRepository.findById(stationId)
                .orElseThrow(() -> new IllegalArgumentException("Station not found: " + stationId));

        ChargerPoint allocated = slotAllocator.allocate(station, connector)
                .orElseThrow(() -> new IllegalStateException("No available " + connector.standardName() + " charger"));

        BookingState state = BookingState.REQUESTED;
        Money total = pricingStrategy.calculateTotal(station.getRatePerHour(), hours);
        String bookingId = "BK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        String txnId = paymentProcessor.processPayment(bookingId, total);
        state = state.transitionTo(BookingState.CONFIRMED);

        notificationPort.notifyUser(
                userEmail,
                "Booking " + bookingId + " [" + state + "] at " + station.getName()
                        + " | Charger: " + allocated.getChargerId() + " (" + allocated.getPowerKw() + " kW)"
                        + " | Paid: " + total + " | Ref: " + txnId
        );
        return bookingId;
    }
}
