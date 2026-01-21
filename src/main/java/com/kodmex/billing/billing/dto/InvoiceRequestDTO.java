// ===================== BILLING =====================

// InvoiceRequestDTO.java
package com.kodmex.billing.billing.dto;

import lombok.*;
import java.util.UUID;
import java.math.BigDecimal;

@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class InvoiceRequestDTO {
    private String invoiceNumber;
    private UUID storeId;
    private UUID cashierId;
    private String customerName;
    private String customerMobile;
    private BigDecimal subTotal;
    private BigDecimal taxTotal;
    private BigDecimal discountTotal;
    private BigDecimal grandTotal;
    private String paymentStatus;
    private String paymentMode;
}
