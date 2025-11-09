package com.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class RevenueCategory {
    private Long id;
    private String name;
    private String description;
    private Revenue.RevenueType type;
}