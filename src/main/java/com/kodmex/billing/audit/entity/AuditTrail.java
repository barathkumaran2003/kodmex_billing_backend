// ===================== AUDIT =====================

// AuditTrail.java
package com.kodmex.billing.audit.entity;

import com.kodmex.billing.core.entity.Store;
import com.kodmex.billing.core.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "trail", schema = "audit")
@Getter @Builder @NoArgsConstructor @AllArgsConstructor
public class AuditTrail implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String actionType;
    private String tableName;
    private UUID recordId;

    @Column(columnDefinition = "jsonb")
    private String oldData;

    @Column(columnDefinition = "jsonb")
    private String newData;

    private String ipAddress;
    private String userAgent;

    @CreationTimestamp
    private OffsetDateTime createdAt;
}
