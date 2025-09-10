package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.Data;


@Data
@Embeddable
@Access(AccessType.FIELD)
@Schema(description = "Address information")
public class Address {

    @Schema(description = "Street address", example = "123 Main St")
    private String address;

    @Schema(description = "City", example = "New York")
    private String city;

    @Schema(description = "State", example = "NY")
    private String state;

    @Schema(description = "State code", example = "NY")
    private String stateCode;

    @Schema(description = "Postal code", example = "10001")
    private String postalCode;

    @Embedded
    @Schema(description = "Geographical coordinates")
    private Coordinates coordinates;

    @Schema(description = "Country", example = "USA")
    private String country;
}