package com.eazybytes.accounts.dto;

import com.eazybytes.accounts.external.dto.CardsDto;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AccountsDto {

    @NotEmpty(message = "Account Number can not be empty or null")
    @Pattern(regexp = "(^$|[0-9]{10})", message = "Account number must be 10 digits")
    private Long accountNumber;

    @NotEmpty(message = "Account Type can not be null or empty")
    private String accountType;

    @NotEmpty(message = "Branch Address can not be null or empty")
    private String branchAddress;

    @NotNull(message = "Card Requirement can not be null. Should be either true or false.")
    private boolean isCardRequired;

    private CardsDto cardInfo;
}
