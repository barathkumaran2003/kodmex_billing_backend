// ===================== CORE =====================

// Store.java
package com.kodmex.billing.core.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "stores", schema = "core")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Store implements Serializable {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String address;

    @Column(unique = true)
    private String gstNumber;

    private String contactNumber;

    private Boolean isActive;

    @CreationTimestamp
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    private OffsetDateTime updatedAt;
}
