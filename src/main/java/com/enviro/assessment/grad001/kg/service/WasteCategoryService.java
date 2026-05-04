package com.enviro.assessment.grad001.kg.service;

import com.enviro.assessment.grad001.kg.dto.WasteCategoryDTO;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;

import java.util.List;

public interface WasteCategoryService {

    List<WasteCategory> getAllCategories();

    WasteCategory getCategoryById(Long id);

    WasteCategory createCategory(WasteCategoryDTO dto);

    WasteCategory updateCategory(Long id, WasteCategoryDTO dto);

    void deleteCategory(Long id);
}
