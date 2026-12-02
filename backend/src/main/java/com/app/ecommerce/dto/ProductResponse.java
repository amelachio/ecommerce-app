package com.app.ecommerce.dto;

import java.math.BigDecimal;

public record ProductResponse(Long id, String name, String description,
                              BigDecimal price, Long categoryId, String categoryName) {
}
