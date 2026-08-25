package com.ems.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "salaries")
public class Salary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal basicSalary;

    private BigDecimal deductions;

    private BigDecimal bonuses;

    @OneToOne(mappedBy = "salary")
    private Employee employee;
}
