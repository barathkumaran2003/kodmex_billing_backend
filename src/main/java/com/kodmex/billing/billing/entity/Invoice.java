// ===================== BILLING =====================

// Invoice.java
package com.kodmex.billing.billing.entity;

import com.kodmex.billing.core.entity.Store;
import com.kodmex.billing.core.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "invoices", schema = "billing")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Invoice implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @Column(nullable = false, unique = true)
    private String invoiceNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cashier_id", nullable = false)
    private User cashier;

    private String customerName;
    private String customerMobile;
    private Double subTotal;
    private Double taxTotal;
    private Double discountTotal;
    private Double grandTotal;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    @CreationTimestamp
    private OffsetDateTime createdAt;

    @OneToMany(mappedBy = "invoice", fetch = FetchType.LAZY)
    private List<InvoiceItem> items;
}
