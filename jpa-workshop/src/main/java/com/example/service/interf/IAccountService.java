package com.example.service.interf;

import java.util.List;

import com.example.dto.AccountRequestDTO;
import com.example.dto.AccountResponseDTO;

public interface  IAccountService {

    List<AccountResponseDTO> findAllByOwner(Long ownerId);
    AccountResponseDTO findByIdAndOwner(Long id, Long ownerId);
    AccountResponseDTO create(AccountRequestDTO responseDTO, Long ownerId);
    AccountResponseDTO update(Long id, AccountRequestDTO requestDTO, Long owenrId);
    void delete(Long id, Long ownerId);

}
