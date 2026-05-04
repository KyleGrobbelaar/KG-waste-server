package com.enviro.assessment.grad001.kg;

import com.enviro.assessment.grad001.kg.dto.DisposalGuidelineDTO;
import com.enviro.assessment.grad001.kg.entity.DisposalGuideline;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;
import com.enviro.assessment.grad001.kg.exception.ResourceNotFoundException;
import com.enviro.assessment.grad001.kg.repository.DisposalGuidelineRepository;
import com.enviro.assessment.grad001.kg.repository.WasteCategoryRepository;
import com.enviro.assessment.grad001.kg.service.DisposalGuidelineServiceImpl;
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
class DisposalGuidelineServiceTest {

    @Mock
    private DisposalGuidelineRepository guidelineRepository;

    @Mock
    private WasteCategoryRepository wasteCategoryRepository;

    @InjectMocks
    private DisposalGuidelineServiceImpl guidelineService;

    private WasteCategory plasticCategory;
    private DisposalGuideline guideline1;
    private DisposalGuideline guideline2;

    @BeforeEach
    void setUp() {
        plasticCategory = new WasteCategory("Plastic", "All types of plastic waste");
        plasticCategory.setId(1L);

        guideline1 = new DisposalGuideline("Rinse Containers", "Rinse before recycling", plasticCategory);
        guideline1.setId(1L);

        guideline2 = new DisposalGuideline("Check Number", "Check recycling number", plasticCategory);
        guideline2.setId(2L);
    }

    @Test
    void getAllGuidelines_shouldReturnAll() {
        when(guidelineRepository.findAll()).thenReturn(Arrays.asList(guideline1, guideline2));

        List<DisposalGuideline> result = guidelineService.getAllGuidelines();

        assertEquals(2, result.size());
    }

    @Test
    void getGuidelineById_shouldReturnGuideline_whenExists() {
        when(guidelineRepository.findById(1L)).thenReturn(Optional.of(guideline1));

        DisposalGuideline result = guidelineService.getGuidelineById(1L);

        assertNotNull(result);
        assertEquals("Rinse Containers", result.getTitle());
    }

    @Test
    void getGuidelineById_shouldThrow_whenNotFound() {
        when(guidelineRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> guidelineService.getGuidelineById(99L));
    }

    @Test
    void getGuidelinesByCategoryId_shouldReturnGuidelines() {
        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));
        when(guidelineRepository.findByWasteCategoryId(1L)).thenReturn(Arrays.asList(guideline1, guideline2));

        List<DisposalGuideline> result = guidelineService.getGuidelinesByCategoryId(1L);

        assertEquals(2, result.size());
    }

    @Test
    void getGuidelinesByCategoryId_shouldThrow_whenCategoryNotFound() {
        when(wasteCategoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> guidelineService.getGuidelinesByCategoryId(99L));
    }

    @Test
    void createGuideline_shouldSaveAndReturn() {
        DisposalGuidelineDTO dto = new DisposalGuidelineDTO("New Guideline", "New description", 1L);

        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));
        when(guidelineRepository.save(any(DisposalGuideline.class))).thenReturn(guideline1);

        DisposalGuideline result = guidelineService.createGuideline(dto);

        assertNotNull(result);
        verify(guidelineRepository, times(1)).save(any(DisposalGuideline.class));
    }

    @Test
    void deleteGuideline_shouldDelete_whenExists() {
        when(guidelineRepository.findById(1L)).thenReturn(Optional.of(guideline1));
        doNothing().when(guidelineRepository).delete(guideline1);

        assertDoesNotThrow(() -> guidelineService.deleteGuideline(1L));
        verify(guidelineRepository, times(1)).delete(guideline1);
    }
}
