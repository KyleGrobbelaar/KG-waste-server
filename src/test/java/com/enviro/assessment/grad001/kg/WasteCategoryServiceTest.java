package com.enviro.assessment.grad001.kg;

import com.enviro.assessment.grad001.kg.dto.WasteCategoryDTO;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;
import com.enviro.assessment.grad001.kg.exception.ResourceNotFoundException;
import com.enviro.assessment.grad001.kg.repository.WasteCategoryRepository;
import com.enviro.assessment.grad001.kg.service.WasteCategoryServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WasteCategoryServiceTest {

    @Mock
    private WasteCategoryRepository wasteCategoryRepository;

    @InjectMocks
    private WasteCategoryServiceImpl wasteCategoryService;

    private WasteCategory plasticCategory;
    private WasteCategory glassCategory;

    @BeforeEach
    void setUp() {
        plasticCategory = new WasteCategory("Plastic", "All types of plastic waste");
        plasticCategory.setId(1L);

        glassCategory = new WasteCategory("Glass", "Glass bottles and jars");
        glassCategory.setId(2L);
    }

    @Test
    void getAllCategories_shouldReturnAllCategories() {
        when(wasteCategoryRepository.findAll()).thenReturn(Arrays.asList(plasticCategory, glassCategory));

        List<WasteCategory> result = wasteCategoryService.getAllCategories();

        assertEquals(2, result.size());
        verify(wasteCategoryRepository, times(1)).findAll();
    }

    @Test
    void getCategoryById_shouldReturnCategory_whenExists() {
        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));

        WasteCategory result = wasteCategoryService.getCategoryById(1L);

        assertNotNull(result);
        assertEquals("Plastic", result.getName());
    }

    @Test
    void getCategoryById_shouldThrowException_whenNotFound() {
        when(wasteCategoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> wasteCategoryService.getCategoryById(99L));
    }

    @Test
    void createCategory_shouldSaveAndReturnCategory() {
        WasteCategoryDTO dto = new WasteCategoryDTO("Metal", "Metal waste items");
        WasteCategory saved = new WasteCategory("Metal", "Metal waste items");
        saved.setId(3L);

        when(wasteCategoryRepository.save(any(WasteCategory.class))).thenReturn(saved);

        WasteCategory result = wasteCategoryService.createCategory(dto);

        assertNotNull(result);
        assertEquals("Metal", result.getName());
        assertEquals(3L, result.getId());
        verify(wasteCategoryRepository, times(1)).save(any(WasteCategory.class));
    }

    @Test
    void updateCategory_shouldUpdateAndReturnCategory() {
        WasteCategoryDTO dto = new WasteCategoryDTO("Updated Plastic", "Updated description");

        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));
        when(wasteCategoryRepository.save(any(WasteCategory.class))).thenReturn(plasticCategory);

        WasteCategory result = wasteCategoryService.updateCategory(1L, dto);

        assertNotNull(result);
        assertEquals("Updated Plastic", result.getName());
        verify(wasteCategoryRepository, times(1)).save(any(WasteCategory.class));
    }

    @Test
    void deleteCategory_shouldDeleteCategory_whenExists() {
        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));
        doNothing().when(wasteCategoryRepository).delete(plasticCategory);

        assertDoesNotThrow(() -> wasteCategoryService.deleteCategory(1L));
        verify(wasteCategoryRepository, times(1)).delete(plasticCategory);
    }

    @Test
    void deleteCategory_shouldThrowException_whenNotFound() {
        when(wasteCategoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> wasteCategoryService.deleteCategory(99L));
    }
}
