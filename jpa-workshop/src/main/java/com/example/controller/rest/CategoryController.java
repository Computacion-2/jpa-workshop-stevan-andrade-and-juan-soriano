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
import com.example.dto.CategoryRequestDTO;
import com.example.dto.CategoryResponseDTO;
import com.example.security.AppUserDetails;
import com.example.service.interf.ICategoryService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController 
@RequestMapping("/api/categories")
@RequiredArgsConstructor 
@Tag(name = "Categories", description = "Own categories CRUD, Reading with TRANSACTION_READ, Writing with TRANSACTION_WRITE")
@SecurityRequirement(name = OpenApiConfig.BEARER_AUTH)
public class CategoryController {
    
    private final ICategoryService categoryService;

    @GetMapping
    public List<CategoryResponseDTO> findAll(@AuthenticationPrincipal AppUserDetails principal) {
        return categoryService.findAllByOwner(principal.getId());
    }

    @GetMapping("/{id}")
    public CategoryResponseDTO findById(@PathVariable Long id, @AuthenticationPrincipal AppUserDetails principal) {
        return categoryService.findByIdAndOwner(id, principal.getId());
    }

    @PostMapping 
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponseDTO create(@Valid @RequestBody CategoryRequestDTO request,
                                      @AuthenticationPrincipal AppUserDetails principal) {
        return categoryService.create(request, principal.getId());
    }

    @PutMapping ("/{id}")
    public CategoryResponseDTO update(@PathVariable Long id, @Valid @RequestBody CategoryRequestDTO request,
                                      @AuthenticationPrincipal AppUserDetails principal) {
        return categoryService.update(id, request, principal.getId());
    }

    @DeleteMapping ("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, @AuthenticationPrincipal AppUserDetails principal) {
        categoryService.delete(id, principal.getId());
    }

}
