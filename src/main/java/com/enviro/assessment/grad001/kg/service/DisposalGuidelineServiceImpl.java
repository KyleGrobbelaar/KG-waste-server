package com.enviro.assessment.grad001.kg.service;

import com.enviro.assessment.grad001.kg.dto.DisposalGuidelineDTO;
import com.enviro.assessment.grad001.kg.entity.DisposalGuideline;
import com.enviro.assessment.grad001.kg.entity.WasteCategory;
import com.enviro.assessment.grad001.kg.exception.ResourceNotFoundException;
import com.enviro.assessment.grad001.kg.repository.DisposalGuidelineRepository;
import com.enviro.assessment.grad001.kg.repository.WasteCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisposalGuidelineServiceImpl implements DisposalGuidelineService {

    private final DisposalGuidelineRepository guidelineRepository;
    private final WasteCategoryRepository wasteCategoryRepository;

    public DisposalGuidelineServiceImpl(DisposalGuidelineRepository guidelineRepository,
                                        WasteCategoryRepository wasteCategoryRepository) {
        this.guidelineRepository = guidelineRepository;
        this.wasteCategoryRepository = wasteCategoryRepository;
    }

    @Override
    public List<DisposalGuideline> getAllGuidelines() {
        return guidelineRepository.findAll();
    }

    @Override
    public DisposalGuideline getGuidelineById(Long id) {
        return guidelineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DisposalGuideline", id));
    }

    @Override
    public List<DisposalGuideline> getGuidelinesByCategoryId(Long wasteCategoryId) {
        // Verify category exists
        wasteCategoryRepository.findById(wasteCategoryId)
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", wasteCategoryId));
        return guidelineRepository.findByWasteCategoryId(wasteCategoryId);
    }

    @Override
    public DisposalGuideline createGuideline(DisposalGuidelineDTO dto) {
        WasteCategory category = wasteCategoryRepository.findById(dto.getWasteCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", dto.getWasteCategoryId()));

        DisposalGuideline guideline = new DisposalGuideline();
        guideline.setTitle(dto.getTitle());
        guideline.setDescription(dto.getDescription());
        guideline.setWasteCategory(category);
        return guidelineRepository.save(guideline);
    }

    @Override
    public DisposalGuideline updateGuideline(Long id, DisposalGuidelineDTO dto) {
        DisposalGuideline existing = getGuidelineById(id);

        WasteCategory category = wasteCategoryRepository.findById(dto.getWasteCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("WasteCategory", dto.getWasteCategoryId()));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setWasteCategory(category);
        return guidelineRepository.save(existing);
    }

    @Override
    public void deleteGuideline(Long id) {
        DisposalGuideline existing = getGuidelineById(id);
        guidelineRepository.delete(existing);
    }
}
