package com.example.dto;

import com.example.model.MovementType;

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
public class CategoryRequestDTO {
    
    @NotBlank 
    private String name;
    @NotNull 
    private MovementType type;
    @NotBlank 
    private String icon;

}
