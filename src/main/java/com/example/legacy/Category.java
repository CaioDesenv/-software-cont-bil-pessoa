package com.example.legacy;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class Category {
    private String id;
    private String name;
    private BigDecimal limit;
    private String description;
}
