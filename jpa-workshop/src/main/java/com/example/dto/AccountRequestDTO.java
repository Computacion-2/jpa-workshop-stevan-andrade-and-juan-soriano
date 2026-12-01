package com.example.dto;

import java.math.BigDecimal;

import com.example.model.AccountType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
@Builder 
public class AccountRequestDTO {
    
    @NotBlank 
    private String name;
    @NotNull 
    private AccountType type;
    @NotNull 
    private BigDecimal balance;
    @NotBlank
    private String currency;

}
