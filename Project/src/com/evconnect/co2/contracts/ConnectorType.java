package com.evconnect.co2.contracts;

/**
 * CO-2: Sealed interface hierarchy establishing a closed contract for EV connector types.
 */
public sealed interface ConnectorType
        permits ConnectorType.CCS2, ConnectorType.Type2AC, ConnectorType.CHAdeMO, ConnectorType.BharatDC001 {

    String standardName();

    record CCS2() implements ConnectorType {
        @Override public String standardName() { return "CCS2 (DC Fast)"; }
    }

    record Type2AC() implements ConnectorType {
        @Override public String standardName() { return "Type 2 (AC)"; }
    }

    record CHAdeMO() implements ConnectorType {
        @Override public String standardName() { return "CHAdeMO"; }
    }

    record BharatDC001() implements ConnectorType {
        @Override public String standardName() { return "Bharat DC-001"; }
    }
}
