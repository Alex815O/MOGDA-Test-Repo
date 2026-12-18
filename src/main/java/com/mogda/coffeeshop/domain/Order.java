package com.mogda.coffeeshop.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public class Order {

    private final String id;
    private final List<OrderItem> items;
    private final Instant createdAt;
    private OrderStatus status;

    public Order(String id, List<OrderItem> items) {
        this.id = id;
        this.items = List.copyOf(items);
        this.createdAt = Instant.now();
        this.status = OrderStatus.RECEIVED;
    }

    public String getId() {
        return id;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public BigDecimal getTotal() {
        return items.stream()
                .map(OrderItem::getLineTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void markPreparing() {
        this.status = OrderStatus.PREPARING;
    }

    public boolean cancel() {
        if (status == OrderStatus.READY || status == OrderStatus.COMPLETED || status == OrderStatus.CANCELLED) {
            return false;
        }
        this.status = OrderStatus.CANCELLED;
        return true;
    }
}
