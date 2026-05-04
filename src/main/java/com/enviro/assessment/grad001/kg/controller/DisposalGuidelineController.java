package com.enviro.assessment.grad001.kg.controller;

import com.enviro.assessment.grad001.kg.dto.DisposalGuidelineDTO;
import com.enviro.assessment.grad001.kg.entity.DisposalGuideline;
import com.enviro.assessment.grad001.kg.service.DisposalGuidelineService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class DisposalGuidelineController {

    private final DisposalGuidelineService guidelineService;

    public DisposalGuidelineController(DisposalGuidelineService guidelineService) {
        this.guidelineService = guidelineService;
    }

    @GetMapping("/disposal-guidelines")
    public ResponseEntity<List<DisposalGuideline>> getAllGuidelines() {
        List<DisposalGuideline> guidelines = guidelineService.getAllGuidelines();
        return ResponseEntity.ok(guidelines);
    }

    @GetMapping("/disposal-guidelines/{id}")
    public ResponseEntity<DisposalGuideline> getGuidelineById(@PathVariable Long id) {
        DisposalGuideline guideline = guidelineService.getGuidelineById(id);
        return ResponseEntity.ok(guideline);
    }

    @GetMapping("/waste-categories/{categoryId}/disposal-guidelines")
    public ResponseEntity<List<DisposalGuideline>> getGuidelinesByCategory(@PathVariable Long categoryId) {
        List<DisposalGuideline> guidelines = guidelineService.getGuidelinesByCategoryId(categoryId);
        return ResponseEntity.ok(guidelines);
    }

    @PostMapping("/disposal-guidelines")
    public ResponseEntity<DisposalGuideline> createGuideline(@Valid @RequestBody DisposalGuidelineDTO dto) {
        DisposalGuideline created = guidelineService.createGuideline(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/disposal-guidelines/{id}")
    public ResponseEntity<DisposalGuideline> updateGuideline(@PathVariable Long id,
                                                              @Valid @RequestBody DisposalGuidelineDTO dto) {
        DisposalGuideline updated = guidelineService.updateGuideline(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/disposal-guidelines/{id}")
    public ResponseEntity<Void> deleteGuideline(@PathVariable Long id) {
        guidelineService.deleteGuideline(id);
        return ResponseEntity.noContent().build();
    }
}
