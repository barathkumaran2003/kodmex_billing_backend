// ===================== INVENTORY =====================

// Seller.java
package com.kodmex.billing.inventory.entity;

import com.kodmex.billing.core.entity.Store;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "sellers", schema = "inventory")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Seller implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @Column(nullable = false)
    private String name;

    private String contactPerson;
    private String mobileNumber;
    private String email;
    private String address;
    private String upiId;
    private String bankDetails;

    private Double balanceDue;

    @Enumerated(EnumType.STRING)
    private SellerStatus status;

    @CreationTimestamp
    private OffsetDateTime createdAt;

    private OffsetDateTime deletedAt;
}
