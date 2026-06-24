package com.example.shortvideo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CategoryRequest {
    private Long id;
    @NotBlank
    private String name;
    private Integer sort;
    private Integer status;
}
