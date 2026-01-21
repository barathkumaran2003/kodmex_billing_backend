// ProductResponseDTO.java
package com.kodmex.billing.inventory.dto;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;
import java.math.BigDecimal;

@Getter @Builder
@NoArgsConstructor @AllArgsConstructor
public class ProductResponseDTO {
    private UUID id;
    private String sku;
    private String name;
    private String category;
    private String unit;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private Integer stockQty;
    private Integer minStockLevel;
    private String status;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
