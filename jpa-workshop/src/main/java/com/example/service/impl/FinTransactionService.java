package com.example.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.FinTransactionRequestDTO;
import com.example.dto.FinTransactionResponseDTO;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.IFinTransactionMapper;
import com.example.model.Account;
import com.example.model.Category;
import com.example.model.FinTransaction;
import com.example.repository.AccountRepository;
import com.example.repository.CategoryRepository;
import com.example.repository.FinTransactionRepository;
import com.example.service.interf.IFinTransactionService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class FinTransactionService implements IFinTransactionService {

    private final FinTransactionRepository finTransactionRepository;
    private final AccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final IFinTransactionMapper finTransactionMapper;

    @Override
    public List<FinTransactionResponseDTO> findAllByOwner(Long ownerId) {
        return finTransactionRepository.findByAccountUserId(ownerId).stream()
                .map(finTransactionMapper::toResponse)
                .toList();
    }

    @Override
    public FinTransactionResponseDTO findByIdAndOwner(Long id, Long ownerId) {
        return finTransactionMapper.toResponse(findOwnedTransaction(id, ownerId));
    }

    @Override
    public FinTransactionResponseDTO create(FinTransactionRequestDTO request, Long ownerId) {
        Account account = findOwnedAccount(request.getAccountId(), ownerId);
        Category category = findOwnedCategory(request.getCategoryId(), ownerId);

        FinTransaction transaction = finTransactionMapper.toEntity(request);
        transaction.setAccount(account);
        transaction.setCategory(category);

        return finTransactionMapper.toResponse(finTransactionRepository.save(transaction));
    }

    @Override
    public FinTransactionResponseDTO update(Long id, FinTransactionRequestDTO request, Long ownerId) {
        FinTransaction transaction = findOwnedTransaction(id, ownerId);

        transaction.setAccount(findOwnedAccount(request.getAccountId(), ownerId));
        transaction.setCategory(findOwnedCategory(request.getCategoryId(), ownerId));
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());
        transaction.setDescription(request.getDescription());
        transaction.setTransactionDate(request.getTransactionDate());

        return finTransactionMapper.toResponse(finTransactionRepository.save(transaction));
    }

    @Override
    public void delete(Long id, Long ownerId) {
        finTransactionRepository.delete(findOwnedTransaction(id, ownerId));
    }

    private FinTransaction findOwnedTransaction(Long id, Long ownerId) {
        FinTransaction transaction = finTransactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + id));

        if (!transaction.getAccount().getUser().getId().equals(ownerId))
            throw new ResourceNotFoundException("Transaction not found with id: " + id);

        return transaction;
    }

    private Account findOwnedAccount(Long accountId, Long ownerId) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + accountId));

        if (!account.getUser().getId().equals(ownerId))
            throw new ResourceNotFoundException("Account not found with id: " + accountId);

        return account;
    }

    private Category findOwnedCategory(Long categoryId, Long ownerId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        if (!category.getUser().getId().equals(ownerId))
            throw new ResourceNotFoundException("Category not found with id: " + categoryId);

        return category;
    }
}
