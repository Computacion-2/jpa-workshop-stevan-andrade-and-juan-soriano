package com.example.service.interf;

import java.util.List;

import com.example.dto.FinTransactionRequestDTO;
import com.example.dto.FinTransactionResponseDTO;

public interface IFinTransactionService {

    List<FinTransactionResponseDTO> findAllByOwner(Long ownerId);

    FinTransactionResponseDTO findByIdAndOwner(Long id, Long ownerId);

    FinTransactionResponseDTO create(FinTransactionRequestDTO request, Long ownerId);

    FinTransactionResponseDTO update(Long id, FinTransactionRequestDTO request, Long ownerId);

    void delete(Long id, Long ownerId);
    
}