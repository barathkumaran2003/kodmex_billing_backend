// ===================== HR =====================

// Employee.java
package com.kodmex.billing.hr.entity;

import com.kodmex.billing.core.entity.Store;
import com.kodmex.billing.core.entity.User;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "employees", schema = "hr")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Employee implements Serializable {
    @Id @GeneratedValue
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false)
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    private String fullName;
    private String designation;
    private Double baseSalary;
    private LocalDate joiningDate;

    @Enumerated(EnumType.STRING)
    private EmployeeStatus status;
}
