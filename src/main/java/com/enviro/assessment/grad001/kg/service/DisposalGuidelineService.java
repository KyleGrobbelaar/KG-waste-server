package com.enviro.assessment.grad001.kg.service;

import com.enviro.assessment.grad001.kg.dto.DisposalGuidelineDTO;
import com.enviro.assessment.grad001.kg.entity.DisposalGuideline;

import java.util.List;

public interface DisposalGuidelineService {

    List<DisposalGuideline> getAllGuidelines();

    DisposalGuideline getGuidelineById(Long id);

    List<DisposalGuideline> getGuidelinesByCategoryId(Long wasteCategoryId);

    DisposalGuideline createGuideline(DisposalGuidelineDTO dto);

    DisposalGuideline updateGuideline(Long id, DisposalGuidelineDTO dto);

    void deleteGuideline(Long id);
}
