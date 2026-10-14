package com.ecommerce.inventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @GeneratedValue(strategy = GenerationType.SEQUENCE)
 * @GeneratedValue(strategy = GenerationType.AUTO)
 * @GeneratedValue(strategy = GenerationType.UUID)
 * @GeneratedValue(strategy = GenerationType.TABLE)
 **/


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "processed_order", uniqueConstraints = @UniqueConstraint(columnNames = "orderId"))
public class ProcessedOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,unique = true)
    private String orderId;
    private LocalDateTime processAt;
}
