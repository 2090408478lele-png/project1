package com.example.shortvideo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VideoPublishRequest {
    @NotBlank
    private String title;
    private String description;
    @NotNull
    private Long categoryId;
    private String tags;
    @NotBlank
    private String videoUrl;
    @NotBlank
    private String coverUrl;
}
