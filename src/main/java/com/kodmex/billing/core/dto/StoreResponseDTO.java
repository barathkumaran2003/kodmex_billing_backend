// StoreResponseDTO.java
package com.kodmex.billing.core.dto;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter @Builder
@NoArgsConstructor @AllArgsConstructor
public class StoreResponseDTO {
    private UUID id;
    private String name;
    private String address;
    private String gstNumber;
    private String contactNumber;
    private Boolean isActive;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
