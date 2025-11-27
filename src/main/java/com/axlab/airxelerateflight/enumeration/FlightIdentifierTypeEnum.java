package com.axlab.airxelerateflight.enumeration;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum FlightIdentifierTypeEnum {
    ID("ID"),
    NUMBER("Number");

    private final String label;

}
