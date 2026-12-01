package com.example.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.model.MovementType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class FinTransactionRequestDTO {

    @NotNull (message = "El id de la cuenta es obligatorio")
    private Long accountId;

    @NotNull(message = "El id de la categoria es obligatorio")
    private Long categoryId;

    @NotNull(message = "El monto es obligatorio")
    @Positive (message = "El monto debe ser mayor a cero")
    private BigDecimal amount;

    @NotNull(message = "El tipo de movimiento es obligatorio")
    private MovementType type;

    @Size (max = 255)
    private String description;

    @NotNull(message = "La fecha de la transaccion es obligatoria")
    private LocalDate transactionDate;
    
}