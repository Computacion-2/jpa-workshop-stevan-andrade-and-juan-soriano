package com.example.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.dto.AccountRequestDTO;
import com.example.dto.AccountResponseDTO;
import com.example.model.Account;

@Mapper(componentModel = "spring")
public interface IAccountMapper {
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "transactions", ignore = true)
    public Account toEntity(AccountRequestDTO accountRequestDTO);

    public AccountResponseDTO toResponse(Account account);
}
