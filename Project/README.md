# EVConnect - Electric Vehicle Charging Management Platform

**Course:** Advanced Object Oriented Programming (AOOP) with Java  
**Academic Year:** 2026-27  
**Institution:** KL University (Koneru Lakshmaiah Education Foundation), Hyderabad Campus  
**Team Members:**
- Revanth Reddy (2520030424)
- Akhil (2520030423)
- Advik (2520039623)

**Guide:** Dr. D. Pratima, Assistant Professor, CSE

---

## Project Structure & CO Mapping

This repository implements the core domain model, contracts, design patterns, and architectural principles from the project abstract (`AOOP Abstract.pdf`) mapped directly to **CO-1, CO-2, and CO-3** case studies.

### CO-1: Value Objects, Entities, Aggregates & Invariants (`com.evconnect.co1.domain`)
- `Currency.java` – Closed enum with minor units (`INR`, `USD`, `EUR`).
- `Money.java` – Immutable value object storing amounts in minor units (paise/cents) to eliminate floating-point errors. Rejects negatives and currency mismatches.
- `Percentage.java` – Immutable value object (0–100% represented as basis points 0–10000) for discounts/taxes.
- `Quantity.java` – Immutable positive integer value object (e.g., kWh energy units or slot hours).
- `ChargingStation.java` – Entity identified by station ID.
- `ChargerPoint.java` – Entity inside the ChargingStation aggregate.
- `Booking.java` – Aggregate root managing slot reservations and money calculations.

### CO-2: Design by Contract, LSP, ISP, Sealed Classes & Contract Testing (`com.evconnect.co2.contracts`)
- `SlotAllocator.java` – Interface defined with formal Javadoc preconditions, postconditions, and invariants.
- `FirstAvailableSlotAllocator.java` & `FastestChargerSlotAllocator.java` – Valid implementations honoring the contract.
- `SaboteurSlotAllocator.java` – Intentionally defective implementation used to verify the contract test suite.
- `ConnectorType.java` – Sealed interface hierarchy (`CCS2`, `Type2AC`, `CHAdeMO`, `BharatDC001`) representing closed charger types.
- `PaymentProcessor.java` – Role-based interface for `UPIPaymentProcessor`, `CreditCardPaymentProcessor`, and `NetBankingPaymentProcessor`.
- `SlotAllocatorContractTest.java` – Reusable contract test suite executed against all implementations.

### CO-3: SOLID, Dependency Inversion, State Machines, Design Patterns & Reflection (`com.evconnect.co3.*`)
- **Ports & Adapters (DIP):** `ports/StationRepository.java`, `ports/NotificationPort.java`, `adapters/InMemoryStationRepository.java`, `adapters/ConsoleNotificationAdapter.java`.
- **Composition Root:** `EVConnectApplication.java` wiring dependencies cleanly (passes the delete-the-infrastructure test).
- **Explicit State Machine:** `state/BookingState.java` (sealed/enum) replacing error-prone boolean flags with valid transitions (`REQUESTED -> CONFIRMED -> CHARGING -> COMPLETED`, or `CANCELLED`).
- **Structural & Behavioural Patterns:**
  - `patterns/PaymentGatewayAdapter.java` – Adapts an external legacy gateway API to our domain `PaymentProcessor`.
  - `patterns/LoggingPaymentDecorator.java` – Decorator wrapping payment processing with audit logging.
  - `patterns/DynamicPricingStrategy.java` – Strategy pattern for peak/off-peak charging rates.
  - `patterns/BookingEventObserver.java` – Observer pattern for real-time station status updates.
- **Annotations & Reflection:** `annotations/DomainService.java` custom annotation verified via `annotations/ArchitectureValidator.java`.

---

## How to Compile and Run (No External Dependencies Required)

Requires **Java 17+** (uses `sealed` interfaces, records, and switch expressions).

```bash
# Compile all Java files
javac -d out $(find src -name "*.java")

# Run the main EVConnect demo application
java -cp out com.evconnect.co3.EVConnectApplication

# Run the CO-2 Contract Testing Suite
java -cp out com.evconnect.co2.tests.SlotAllocatorContractTest

# Run the CO-3 Reflection-based Design Validator
java -cp out com.evconnect.co3.annotations.ArchitectureValidator
```
