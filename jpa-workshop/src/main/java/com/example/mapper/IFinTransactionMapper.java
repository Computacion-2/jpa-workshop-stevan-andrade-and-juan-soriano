package com.example.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.dto.FinTransactionRequestDTO;
import com.example.dto.FinTransactionResponseDTO;
import com.example.model.FinTransaction;

@Mapper (componentModel = "spring")
public interface IFinTransactionMapper {

    @Mapping (target = "id", ignore = true)
    @Mapping(target = "account", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    FinTransaction toEntity(FinTransactionRequestDTO request);

    @Mapping(target = "accountId", source = "account.id")
    @Mapping(target = "accountName", source = "account.name")
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    FinTransactionResponseDTO toResponse(FinTransaction transaction);
    
}
