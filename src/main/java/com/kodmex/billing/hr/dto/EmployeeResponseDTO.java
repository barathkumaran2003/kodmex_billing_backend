// EmployeeResponseDTO.java
package com.kodmex.billing.hr.dto;

import lombok.*;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter @Builder
@NoArgsConstructor @AllArgsConstructor
public class EmployeeResponseDTO {
    private UUID id;
    private String fullName;
    private String designation;
    private BigDecimal baseSalary;
    private OffsetDateTime joiningDate;
    private String status;
}
