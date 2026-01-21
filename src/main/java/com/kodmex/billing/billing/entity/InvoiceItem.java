// InvoiceItem.java
package com.kodmex.billing.billing.entity;

import com.kodmex.billing.inventory.entity.Product;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name = "invoice_items", schema = "billing")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class InvoiceItem implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private Integer quantity;
    private Double unitPrice;
    private Double taxAmount;
    private Double totalAmount;
}
