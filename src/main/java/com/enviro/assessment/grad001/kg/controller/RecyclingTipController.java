package com.enviro.assessment.grad001.kg.controller;

import com.enviro.assessment.grad001.kg.dto.RecyclingTipDTO;
import com.enviro.assessment.grad001.kg.entity.RecyclingTip;
import com.enviro.assessment.grad001.kg.service.RecyclingTipService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RecyclingTipController {

    private final RecyclingTipService tipService;

    public RecyclingTipController(RecyclingTipService tipService) {
        this.tipService = tipService;
    }

    @GetMapping("/recycling-tips")
    public ResponseEntity<List<RecyclingTip>> getAllTips() {
        List<RecyclingTip> tips = tipService.getAllTips();
        return ResponseEntity.ok(tips);
    }

    @GetMapping("/recycling-tips/{id}")
    public ResponseEntity<RecyclingTip> getTipById(@PathVariable Long id) {
        RecyclingTip tip = tipService.getTipById(id);
        return ResponseEntity.ok(tip);
    }

    @GetMapping("/waste-categories/{categoryId}/recycling-tips")
    public ResponseEntity<List<RecyclingTip>> getTipsByCategory(@PathVariable Long categoryId) {
        List<RecyclingTip> tips = tipService.getTipsByCategoryId(categoryId);
        return ResponseEntity.ok(tips);
    }

    @PostMapping("/recycling-tips")
    public ResponseEntity<RecyclingTip> createTip(@Valid @RequestBody RecyclingTipDTO dto) {
        RecyclingTip created = tipService.createTip(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/recycling-tips/{id}")
    public ResponseEntity<RecyclingTip> updateTip(@PathVariable Long id,
                                                   @Valid @RequestBody RecyclingTipDTO dto) {
        RecyclingTip updated = tipService.updateTip(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/recycling-tips/{id}")
    public ResponseEntity<Void> deleteTip(@PathVariable Long id) {
        tipService.deleteTip(id);
        return ResponseEntity.noContent().build();
    }
}
