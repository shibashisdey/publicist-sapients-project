package com.example.dummy.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Embeddable;
import lombok.Data;


@Data
@Embeddable
@Access(AccessType.FIELD)
@Schema(description = "Cryptocurrency wallet information")
public class Crypto {

    @Schema(description = "Coin name", example = "Bitcoin")
    private String coin;

    @Schema(description = "Wallet address", example = "1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa")
    private String wallet;

    @Schema(description = "Network", example = "BTC")
    private String network;
}