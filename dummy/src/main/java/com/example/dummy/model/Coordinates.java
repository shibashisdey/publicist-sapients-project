package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;
import lombok.Data;


@Data
@Embeddable
@Access(AccessType.FIELD)
@Schema(description = "Geographical coordinates")
public class Coordinates {

    @Schema(description = "Latitude", example = "40.7128")
    private double lat;

    @Schema(description = "Longitude", example = "-74.0060")
    private double lng;
}