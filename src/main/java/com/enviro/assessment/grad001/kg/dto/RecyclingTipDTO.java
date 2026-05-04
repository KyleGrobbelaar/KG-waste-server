package com.enviro.assessment.grad001.kg.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RecyclingTipDTO {

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;

    @NotBlank(message = "Tip is required")
    @Size(max = 1000, message = "Tip must not exceed 1000 characters")
    private String tip;

    @NotNull(message = "Waste category ID is required")
    private Long wasteCategoryId;

    public RecyclingTipDTO() {
    }

    public RecyclingTipDTO(String title, String tip, Long wasteCategoryId) {
        this.title = title;
        this.tip = tip;
        this.wasteCategoryId = wasteCategoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip;
    }

    public Long getWasteCategoryId() {
        return wasteCategoryId;
    }

    public void setWasteCategoryId(Long wasteCategoryId) {
        this.wasteCategoryId = wasteCategoryId;
    }
}
