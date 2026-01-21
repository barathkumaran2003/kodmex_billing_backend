// InvoiceResponseDTO.java
package com.kodmex.billing.billing.dto;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;
import java.math.BigDecimal;

@Getter @Builder
@NoArgsConstructor @AllArgsConstructor
public class InvoiceResponseDTO {
    private UUID id;
    private String invoiceNumber;
    private String customerName;
    private String customerMobile;
    private BigDecimal subTotal;
    private BigDecimal taxTotal;
    private BigDecimal discountTotal;
    private BigDecimal grandTotal;
    private String paymentStatus;
    private String paymentMode;
    private OffsetDateTime createdAt;
}
