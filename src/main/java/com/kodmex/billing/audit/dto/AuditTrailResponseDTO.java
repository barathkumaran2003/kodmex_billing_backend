// ===================== AUDIT =====================

// AuditTrailResponseDTO.java
package com.kodmex.billing.audit.dto;

import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter @Builder
@NoArgsConstructor @AllArgsConstructor
public class AuditTrailResponseDTO {
    private UUID id;
    private UUID storeId;
    private UUID userId;
    private String actionType;
    private String tableName;
    private UUID recordId;
    private String ipAddress;
    private String userAgent;
    private OffsetDateTime createdAt;
}
