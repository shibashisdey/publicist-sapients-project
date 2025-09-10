package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Embeddable
@Access(AccessType.FIELD)
@Schema(description = "Company details")
public class Company {

    @Schema(description = "Department", example = "Engineering")
    private String department;

    @Schema(description = "Company name", example = "Acme Corp")
    private String name;

    @Schema(description = "Job title", example = "Software Engineer")
    private String title;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "address", column = @Column(name = "company_address")),
            @AttributeOverride(name = "city", column = @Column(name = "company_city")),
            @AttributeOverride(name = "state", column = @Column(name = "company_state")),
            @AttributeOverride(name = "stateCode", column = @Column(name = "company_state_code")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "company_postal_code")),
            @AttributeOverride(name = "country", column = @Column(name = "company_country"))
    })
    @Schema(description = "Company address details")
    private Address address;
}