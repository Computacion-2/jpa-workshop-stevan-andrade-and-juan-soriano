package com.example.controller.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.config.OpenApiConfig;
import com.example.dto.AccountRequestDTO;
import com.example.dto.AccountResponseDTO;
import com.example.security.AppUserDetails;
import com.example.service.interf.IAccountService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
@Tag(name = "Accounts", description = "Own Accounts CRUD. Reading with TRANSACTION_READ, Writing with TRANSACTION_WRITE")
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class AccountController {

    private final IAccountService accountService;

    @GetMapping
    public List<AccountResponseDTO> findAll(@AuthenticationPrincipal AppUserDetails principal) {
        return accountService.findAllByOwner(principal.getId());
    }

    @GetMapping("/{id}")
    public AccountResponseDTO findById(@PathVariable Long id, @AuthenticationPrincipal AppUserDetails principal) {
        return accountService.findByIdAndOwner(id, principal.getId());
    }

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponseDTO create(@Valid @RequestBody AccountRequestDTO request,
                                      @AuthenticationPrincipal AppUserDetails principal) {
        return accountService.create(request, principal.getId());
    }

    @PutMapping ("/{id}")
    public AccountResponseDTO update(@PathVariable Long id, @Valid @RequestBody AccountRequestDTO request,
                                      @AuthenticationPrincipal AppUserDetails principal) {
        return accountService.update(id, request, principal.getId());
    }

    @DeleteMapping ("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @AuthenticationPrincipal AppUserDetails principal) {
        accountService.delete(id, principal.getId());
    }
}
