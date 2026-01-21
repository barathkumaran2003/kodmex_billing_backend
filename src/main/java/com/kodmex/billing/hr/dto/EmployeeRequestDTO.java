// ===================== HR =====================

// EmployeeRequestDTO.java
package com.kodmex.billing.hr.dto;

import lombok.*;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class EmployeeRequestDTO {
    private UUID storeId;
    private UUID userId;
    private String fullName;
    private String designation;
    private BigDecimal baseSalary;
    private OffsetDateTime joiningDate;
    private String status;
}
