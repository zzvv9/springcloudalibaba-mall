package com.zzw.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author ZZW
 * @date 2025/4/7
 * @description
 */
@Entity
@Table(name = "orders")
@Data
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long itemId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "sku_id", nullable = false)
//    private Storage storage;

    @Column(name = "product_name", nullable = false, length = 100)
    private String productName;

    @Column(name = "sku_code", nullable = false, length = 50)
    private String skuCode;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    @Column(name = "total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Column(length = 200)
    private String specification;
}
