package com.enviro.assessment.grad001.kg.service;

import com.enviro.assessment.grad001.kg.dto.WasteCategoryDTO;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;
import com.enviro.assessment.grad001.kg.exception.ResourceNotFoundException;
import com.enviro.assessment.grad001.kg.repository.WasteCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WasteCategoryServiceImpl implements WasteCategoryService {

    private final WasteCategoryRepository wasteCategoryRepository;

    public WasteCategoryServiceImpl(WasteCategoryRepository wasteCategoryRepository) {
        this.wasteCategoryRepository = wasteCategoryRepository;
    }

    @Override
    public List<WasteCategory> getAllCategories() {
        return wasteCategoryRepository.findAll();
    }

    @Override
    public WasteCategory getCategoryById(Long id) {
        return wasteCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", id));
    }

    @Override
    public WasteCategory createCategory(WasteCategoryDTO dto) {
        WasteCategory category = new WasteCategory();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return wasteCategoryRepository.save(category);
    }

    @Override
    public WasteCategory updateCategory(Long id, WasteCategoryDTO dto) {
        WasteCategory existing = getCategoryById(id);
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        return wasteCategoryRepository.save(existing);
    }

    @Override
    public void deleteCategory(Long id) {
        WasteCategory existing = getCategoryById(id);
        wasteCategoryRepository.delete(existing);
    }
}
