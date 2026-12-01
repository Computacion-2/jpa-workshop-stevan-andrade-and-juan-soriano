package com.example.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.model.AccountType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder 
public class AccountResponseDTO {
    
    private Long id;
    private String name;
    private AccountType type;
    private BigDecimal balance;
    private String currency;
    private LocalDateTime createdAt;

}
