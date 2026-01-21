// ===================== CORE =====================

// StoreRequestDTO.java
package com.kodmex.billing.core.dto;

import lombok.*;

@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class StoreRequestDTO {
    private String name;
    private String address;
    private String gstNumber;
    private String contactNumber;
    private Boolean isActive;
}
