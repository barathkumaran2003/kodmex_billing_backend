// Payroll.java
package com.kodmex.billing.hr.entity;

import com.kodmex.billing.billing.entity.PaymentMode;
import com.kodmex.billing.core.entity.User;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "payroll", schema = "hr")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Payroll implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "processed_by", nullable = false)
    private User processedBy;

    private Integer salaryMonth;
    private Integer salaryYear;
    private Double amountPaid;

    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;

    private String transactionRef;
    private OffsetDateTime paymentDate;

    @Enumerated(EnumType.STRING)
    private PayrollStatus status;
}
