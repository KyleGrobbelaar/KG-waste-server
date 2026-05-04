package com.enviro.assessment.grad001.kg.service;

import com.enviro.assessment.grad001.kg.dto.RecyclingTipDTO;
import com.enviro.assessment.grad001.kg.entity.RecyclingTip;

import java.util.List;

public interface RecyclingTipService {

    List<RecyclingTip> getAllTips();

    RecyclingTip getTipById(Long id);

    List<RecyclingTip> getTipsByCategoryId(Long wasteCategoryId);

    RecyclingTip createTip(RecyclingTipDTO dto);

    RecyclingTip updateTip(Long id, RecyclingTipDTO dto);

    void deleteTip(Long id);
}
