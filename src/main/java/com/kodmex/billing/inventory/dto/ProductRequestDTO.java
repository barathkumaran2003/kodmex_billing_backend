// ===================== INVENTORY =====================

// ProductRequestDTO.java
package com.kodmex.billing.inventory.dto;

import lombok.*;
import java.util.UUID;
import java.math.BigDecimal;

@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class ProductRequestDTO {
    private UUID storeId;
    private UUID sellerId;
    private String sku;
    private String name;
    private String category;
    private String unit;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private Integer stockQty;
    private Integer minStockLevel;
    private String status;
}
