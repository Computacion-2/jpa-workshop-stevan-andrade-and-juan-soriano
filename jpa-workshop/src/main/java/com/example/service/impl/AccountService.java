package com.example.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.AccountRequestDTO;
import com.example.dto.AccountResponseDTO;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.IAccountMapper;
import com.example.model.Account;
import com.example.model.User;
import com.example.repository.AccountRepository;
import com.example.repository.UserRepository;
import com.example.service.interf.IAccountService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class AccountService implements IAccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final IAccountMapper accountMapper;
    
    @Override
    public List<AccountResponseDTO> findAllByOwner(Long ownerId) {
        return accountRepository.findByUserId(ownerId).stream()
            .map(accountMapper::toResponse)
            .toList();
    }

    @Override
    public AccountResponseDTO findByIdAndOwner(Long id, Long ownerId) {
        return accountMapper.toResponse(findOwnedAccount(id, ownerId));
    }

    @Override
    public AccountResponseDTO create(AccountRequestDTO responseDTO, Long ownerId) {

        User user = userRepository.findById(ownerId).orElseThrow(() -> new ResourceNotFoundException("User wasn't found in DB with id: " + ownerId));

        Account acc = accountMapper.toEntity(responseDTO);
        acc.setUser(user);
        return accountMapper.toResponse(accountRepository.save(acc));

    }

    @Override
    public AccountResponseDTO update(Long id, AccountRequestDTO requestDTO, Long owenrId) {

        Account acc = findOwnedAccount(owenrId, id);

        acc.setName(requestDTO.getName());
        acc.setType(requestDTO.getType());
        acc.setBalance(requestDTO.getBalance());
        acc.setCurrency(requestDTO.getCurrency());

        return accountMapper.toResponse(accountRepository.save(acc));
    }

    @Override
    public void delete(Long id, Long ownerId) {
        accountRepository.delete(findOwnedAccount(id, ownerId));
    }

    private Account findOwnedAccount(Long id, Long ownerId) {
        Account acc = accountRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Account wasn't found in DB with id: " +  id));

        if (!acc.getUser().getId().equals(ownerId)) 
            throw new ResourceNotFoundException("Account with id: " + id + " isn't related with user id: " + ownerId);

        return acc;
    }



}
