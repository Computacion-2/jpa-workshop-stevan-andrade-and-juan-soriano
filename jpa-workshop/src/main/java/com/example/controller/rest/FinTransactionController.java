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
import com.example.dto.FinTransactionRequestDTO;
import com.example.dto.FinTransactionResponseDTO;
import com.example.security.AppUserDetails;
import com.example.service.interf.IFinTransactionService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping ("/api/transactions")
@RequiredArgsConstructor 
@Tag (name = "Transactions", description = "Own transactions CRUD. Reading with TRANSACTION_READ, Writing with TRANSACTION_WRITE")
@SecurityRequirement (name = OpenApiConfig.BEARER_AUTH)
public class FinTransactionController {

    private final IFinTransactionService finTransactionService;

    @GetMapping 
    public List<FinTransactionResponseDTO> findAll(@AuthenticationPrincipal AppUserDetails principal) {
        return finTransactionService.findAllByOwner(principal.getId());
    }

    @GetMapping("/{id}")
    public FinTransactionResponseDTO findById(@PathVariable Long id, @AuthenticationPrincipal AppUserDetails principal) {
        return finTransactionService.findByIdAndOwner(id, principal.getId());
    }

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public FinTransactionResponseDTO create(@Valid @RequestBody FinTransactionRequestDTO request,
                                             @AuthenticationPrincipal AppUserDetails principal) {
        return finTransactionService.create(request, principal.getId());
    }

    @PutMapping ("/{id}")
    public FinTransactionResponseDTO update(@PathVariable Long id, @Valid @RequestBody FinTransactionRequestDTO request,
                                             @AuthenticationPrincipal AppUserDetails principal) {
        return finTransactionService.update(id, request, principal.getId());
    }

    @DeleteMapping ("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @AuthenticationPrincipal AppUserDetails principal) {
        finTransactionService.delete(id, principal.getId());
    }
}
