package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;
import lombok.Data;


@Data
@Embeddable
@Access(AccessType.FIELD)
@Schema(description = "Hair characteristics")
public class Hair {

    @Schema(description = "Hair color", example = "Brown")
    private String color;

    @Schema(description = "Hair type", example = "Curly")
    private String type;
}