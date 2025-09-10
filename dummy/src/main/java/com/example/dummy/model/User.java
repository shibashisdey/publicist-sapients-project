package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.FullTextField;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.Indexed;

@Entity
@Data
@Indexed
@Table(name = "users")
@Access(AccessType.FIELD)
@Schema(description = "User entity representing a system user")
public class User {

    @Id
    @Schema(description = "Unique identifier of the user", example = "1")
    private Long id;

    @NotNull(message = "First name cannot be null")
    @FullTextField
    @Schema(description = "First name of the user", example = "John")
    private String firstName;

    @NotNull(message = "Last name cannot be null")
    @FullTextField
    @Schema(description = "Last name of the user", example = "Doe")
    private String lastName;

    @Schema(description = "Maiden name of the user", example = "Smith")
    private String maidenName;

    @Schema(description = "Age of the user", example = "30")
    private int age;

    @Schema(description = "Gender of the user", example = "Male")
    private String gender;

    @Email(message = "Email should be valid")
    @Column(unique = true)
    @Schema(description = "Email address", example = "john.doe@example.com")
    private String email;

    @Schema(description = "Phone number", example = "+1234567890")
    private String phone;

    @Schema(description = "Username", example = "johndoe")
    private String username;

    @Schema(description = "Password")
    private String password;

    @Schema(description = "Birth date", example = "1989-12-31")
    private String birthDate;

    @Schema(description = "Image URL")
    private String image;

    @Schema(description = "Blood group", example = "O+")
    private String bloodGroup;

    @Schema(description = "Height in cm", example = "180.5")
    private double height;

    @Schema(description = "Weight in kg", example = "75.0")
    private double weight;

    @Schema(description = "Eye color", example = "Blue")
    private String eyeColor;

    @Embedded
    @Schema(description = "Hair details")
    private Hair hair;

    @Schema(description = "IP address", example = "192.168.1.1")
    private String ip;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "address", column = @Column(name = "user_address")),
            @AttributeOverride(name = "city", column = @Column(name = "user_city")),
            @AttributeOverride(name = "state", column = @Column(name = "user_state")),
            @AttributeOverride(name = "stateCode", column = @Column(name = "user_state_code")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "user_postal_code")),
            @AttributeOverride(name = "country", column = @Column(name = "user_country")),
            @AttributeOverride(name = "coordinates.lat", column = @Column(name = "user_lat")),
            @AttributeOverride(name = "coordinates.lng", column = @Column(name = "user_lng"))
    })
    @Schema(description = "User's address details")
    private Address address;

    @Schema(description = "MAC address", example = "00-14-22-01-23-45")
    private String macAddress;

    @Schema(description = "University name", example = "Harvard University")
    private String university;

    @Embedded
    @Schema(description = "Bank details")
    private Bank bank;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "address", column = @Column(name = "company_address")),
            @AttributeOverride(name = "city", column = @Column(name = "company_city")),
            @AttributeOverride(name = "state", column = @Column(name = "company_state")),
            @AttributeOverride(name = "stateCode", column = @Column(name = "company_state_code")),
            @AttributeOverride(name = "postalCode", column = @Column(name = "company_postal_code")),
            @AttributeOverride(name = "country", column = @Column(name = "company_country")),
            @AttributeOverride(name = "coordinates.lat", column = @Column(name = "company_lat")),
            @AttributeOverride(name = "coordinates.lng", column = @Column(name = "company_lng"))
    })
    @Schema(description = "Company details")
    private Company company;

    @Schema(description = "Employer Identification Number", example = "12-3456789")
    private String ein;

    @FullTextField
    @Schema(description = "Social Security Number", example = "123-45-6789")
    private String ssn;

    @Schema(description = "User agent string")
    private String userAgent;

    @Embedded
    @Schema(description = "Cryptocurrency wallet details")
    private Crypto crypto;

    @Schema(description = "Role of the user", example = "admin")
    private String role;
}