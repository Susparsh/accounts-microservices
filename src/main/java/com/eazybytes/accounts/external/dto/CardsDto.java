package com.eazybytes.accounts.external.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class CardsDto {

    @NotEmpty(message = "Account Number can not be empty or null")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be 10 digits")
    private Long accountNumber;

    @NotEmpty(message = "Mobile Number can not be empty or null")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    private String mobileNumber;

    @NotEmpty(message = "Card Number can not be empty or null")
    @Pattern(regexp = "(^$|[0-9]{12})", message = "Card number must be 12 digits")
    private String cardNumber;

    @NotEmpty(message = "Card Type can not be empty or null")
    private String cardType;

    @Positive(message = "Total card limit should be greater than 0")
    private Integer totalLimit;

    @PositiveOrZero(message = "Amount used can not be less than 0")
    private Integer amountUsed;

    private Integer availableAmount;

}

