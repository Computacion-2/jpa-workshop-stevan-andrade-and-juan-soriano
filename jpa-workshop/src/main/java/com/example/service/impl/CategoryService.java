package com.example.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.dto.CategoryRequestDTO;
import com.example.dto.CategoryResponseDTO;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.ICategoryMapper;
import com.example.model.Category;
import com.example.model.User;
import com.example.repository.CategoryRepository;
import com.example.repository.UserRepository;
import com.example.service.interf.ICategoryService;

import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class CategoryService implements ICategoryService {
    
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final ICategoryMapper categoryMapper;

    @Override
    public List<CategoryResponseDTO> findAllByOwner(Long ownerId) {
        return categoryRepository.findByUserId(ownerId).stream()
            .map(categoryMapper::toResponse)
            .toList();
    }

    @Override
    public CategoryResponseDTO findByIdAndOwner(Long id, Long owner) {
        return categoryMapper.toResponse(findOwnedCategory(id, owner));
    }

    @Override
    public CategoryResponseDTO create(CategoryRequestDTO requestDTO, Long ownerId) {

        User user = userRepository.findById(ownerId).orElseThrow(
            () -> new ResourceNotFoundException("User no found with id: " + ownerId)
        );

        Category category = categoryMapper.toEntity(requestDTO);
        category.setUser(user);
        return categoryMapper.toResponse(categoryRepository.save(category));

    }

    @Override
    public CategoryResponseDTO update(Long id, CategoryRequestDTO requestDTO, Long ownerId) {
        Category category = findOwnedCategory(id, ownerId);

        category.setName(requestDTO.getName());
        category.setType(requestDTO.getType());
        category.setIcon(requestDTO.getIcon());

        return categoryMapper.toResponse(categoryRepository.save(category));

    }

    @Override
    public void delete(Long id, Long ownerId) {
        categoryRepository.delete(findOwnedCategory(id, ownerId));
    }

    private Category findOwnedCategory(Long id, Long ownerId) {

        Category category = categoryRepository.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Category wasn't found with id: " + id));

        if (!category.getUser().getId().equals(ownerId)) 
            throw new ResourceNotFoundException("Category wasn't found with id: " + id);

        return category;
    }


}
