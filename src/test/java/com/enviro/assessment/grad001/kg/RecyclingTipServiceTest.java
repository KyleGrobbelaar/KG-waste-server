package com.enviro.assessment.grad001.kg;

import com.enviro.assessment.grad001.kg.dto.RecyclingTipDTO;
import com.enviro.assessment.grad001.kg.entity.RecyclingTip;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;
import com.enviro.assessment.grad001.kg.exception.ResourceNotFoundException;
import com.enviro.assessment.grad001.kg.repository.RecyclingTipRepository;
import com.enviro.assessment.grad001.kg.repository.WasteCategoryRepository;
import com.enviro.assessment.grad001.kg.service.RecyclingTipServiceImpl;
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
class RecyclingTipServiceTest {

    @Mock
    private RecyclingTipRepository tipRepository;

    @Mock
    private WasteCategoryRepository wasteCategoryRepository;

    @InjectMocks
    private RecyclingTipServiceImpl tipService;

    private WasteCategory plasticCategory;
    private RecyclingTip tip1;
    private RecyclingTip tip2;

    @BeforeEach
    void setUp() {
        plasticCategory = new WasteCategory("Plastic", "All types of plastic waste");
        plasticCategory.setId(1L);

        tip1 = new RecyclingTip("Reuse Bags", "Keep plastic bags for reuse", plasticCategory);
        tip1.setId(1L);

        tip2 = new RecyclingTip("Buy Recyclable", "Choose recyclable packaging", plasticCategory);
        tip2.setId(2L);
    }

    @Test
    void getAllTips_shouldReturnAll() {
        when(tipRepository.findAll()).thenReturn(Arrays.asList(tip1, tip2));

        List<RecyclingTip> result = tipService.getAllTips();

        assertEquals(2, result.size());
    }

    @Test
    void getTipById_shouldReturnTip_whenExists() {
        when(tipRepository.findById(1L)).thenReturn(Optional.of(tip1));

        RecyclingTip result = tipService.getTipById(1L);

        assertNotNull(result);
        assertEquals("Reuse Bags", result.getTitle());
    }

    @Test
    void getTipById_shouldThrow_whenNotFound() {
        when(tipRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> tipService.getTipById(99L));
    }

    @Test
    void getTipsByCategoryId_shouldReturnTips() {
        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));
        when(tipRepository.findByWasteCategoryId(1L)).thenReturn(Arrays.asList(tip1, tip2));

        List<RecyclingTip> result = tipService.getTipsByCategoryId(1L);

        assertEquals(2, result.size());
    }

    @Test
    void getTipsByCategoryId_shouldThrow_whenCategoryNotFound() {
        when(wasteCategoryRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> tipService.getTipsByCategoryId(99L));
    }

    @Test
    void createTip_shouldSaveAndReturn() {
        RecyclingTipDTO dto = new RecyclingTipDTO("New Tip", "New tip content", 1L);

        when(wasteCategoryRepository.findById(1L)).thenReturn(Optional.of(plasticCategory));
        when(tipRepository.save(any(RecyclingTip.class))).thenReturn(tip1);

        RecyclingTip result = tipService.createTip(dto);

        assertNotNull(result);
        verify(tipRepository, times(1)).save(any(RecyclingTip.class));
    }

    @Test
    void deleteTip_shouldDelete_whenExists() {
        when(tipRepository.findById(1L)).thenReturn(Optional.of(tip1));
        doNothing().when(tipRepository).delete(tip1);

        assertDoesNotThrow(() -> tipService.deleteTip(1L));
        verify(tipRepository, times(1)).delete(tip1);
    }
}
