package com.enviro.assessment.grad001.kg.service;

import com.enviro.assessment.grad001.kg.dto.RecyclingTipDTO;
import com.enviro.assessment.grad001.kg.entity.RecyclingTip;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;
import com.enviro.assessment.grad001.kg.exception.ResourceNotFoundException;
import com.enviro.assessment.grad001.kg.repository.RecyclingTipRepository;
import com.enviro.assessment.grad001.kg.repository.WasteCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecyclingTipServiceImpl implements RecyclingTipService {

    private final RecyclingTipRepository tipRepository;
    private final WasteCategoryRepository wasteCategoryRepository;

    public RecyclingTipServiceImpl(RecyclingTipRepository tipRepository,
                                   WasteCategoryRepository wasteCategoryRepository) {
        this.tipRepository = tipRepository;
        this.wasteCategoryRepository = wasteCategoryRepository;
    }

    @Override
    public List<RecyclingTip> getAllTips() {
        return tipRepository.findAll();
    }

    @Override
    public RecyclingTip getTipById(Long id) {
        return tipRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("RecyclingTip", id));
    }

    @Override
    public List<RecyclingTip> getTipsByCategoryId(Long wasteCategoryId) {
        // Verify category exists
        wasteCategoryRepository.findById(wasteCategoryId)
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", wasteCategoryId));
        return tipRepository.findByWasteCategoryId(wasteCategoryId);
    }

    @Override
    public RecyclingTip createTip(RecyclingTipDTO dto) {
        WasteCategory category = wasteCategoryRepository.findById(dto.getWasteCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", dto.getWasteCategoryId()));

        RecyclingTip tip = new RecyclingTip();
        tip.setTitle(dto.getTitle());
        tip.setTip(dto.getTip());
        tip.setWasteCategory(category);
        return tipRepository.save(tip);
    }

    @Override
    public RecyclingTip updateTip(Long id, RecyclingTipDTO dto) {
        RecyclingTip existing = getTipById(id);

        WasteCategory category = wasteCategoryRepository.findById(dto.getWasteCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", dto.getWasteCategoryId()));

        existing.setTitle(dto.getTitle());
        existing.setTip(dto.getTip());
        existing.setWasteCategory(category);
        return tipRepository.save(existing);
    }

    @Override
    public void deleteTip(Long id) {
        RecyclingTip existing = getTipById(id);
        tipRepository.delete(existing);
    }
}
