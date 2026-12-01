package com.example.service.interf;

import java.util.List;

import com.example.dto.CategoryRequestDTO;
import com.example.dto.CategoryResponseDTO;

public interface ICategoryService {
    
    List<CategoryResponseDTO> findAllByOwner(Long ownerId);
    CategoryResponseDTO findByIdAndOwner(Long id, Long owner);
    CategoryResponseDTO create(CategoryRequestDTO requestDTO, Long ownerId);
    CategoryResponseDTO update(Long id, CategoryRequestDTO requestDTO, Long ownerId);
    void delete(Long id, Long ownerId);

}
