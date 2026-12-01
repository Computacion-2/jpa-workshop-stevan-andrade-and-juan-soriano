package com.example.dto;

import java.math.BigDecimal;

import com.example.model.AccountType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
@Builder 
public class AccountRequestDTO {
    
    private String name;
    private AccountType type;
    private BigDecimal balance;
    private String currency;

}
