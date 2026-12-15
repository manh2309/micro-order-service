package com.xxxx.orderservice.entity;

import com.xxxx.orderservice.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

@Entity
@Getter
@Setter
@Table(name = "orders")
public class Order extends BaseEntity {
    @Id
    @GeneratedValue(generator = "uuid")
    @UuidGenerator
    private String id;

    @Column(name = "customer_id")
    private String customerId;

    private String status = OrderStatus.PENDING.name();

    @Column(name = "total_amount")
    private Integer totalAmount;
}
