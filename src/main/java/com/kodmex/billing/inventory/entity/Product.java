// Product.java
package com.kodmex.billing.inventory.entity;

import com.kodmex.billing.core.entity.Store;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "products", schema = "inventory")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Product implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id")
    private Seller seller;

    @Column(unique = true)
    private String sku;

    @Column(nullable = false)
    private String name;

    private String category;
    private String unit;

    private Double purchasePrice;
    private Double sellingPrice;
    private Integer stockQty;
    private Integer minStockLevel;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    @CreationTimestamp
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    private OffsetDateTime updatedAt;

    private OffsetDateTime deletedAt;
}
