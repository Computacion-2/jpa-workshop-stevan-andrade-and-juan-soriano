package com.example.dto;

import com.example.model.MovementType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
@Builder 
public class CategoryResponseDTO {
    
    private Long id;
    private String name;
    private MovementType type;
    private String icon;

}
