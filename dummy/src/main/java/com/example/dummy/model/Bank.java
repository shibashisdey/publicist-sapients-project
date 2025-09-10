package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;
import lombok.Data;


@Data
@Embeddable
@Access(AccessType.FIELD)
@Schema(description = "Bank account information")
public class Bank {

    @Schema(description = "Card expiry date", example = "12/25")
    private String cardExpire;

    @Schema(description = "Card number", example = "4111111111111111")
    private String cardNumber;

    @Schema(description = "Card type", example = "Visa")
    private String cardType;

    @Schema(description = "Currency", example = "USD")
    private String currency;

    @Schema(description = "IBAN number", example = "DE89370400440532013000")
    private String iban;
}