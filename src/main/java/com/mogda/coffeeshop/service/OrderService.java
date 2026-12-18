package com.mogda.coffeeshop.service;

import com.mogda.coffeeshop.domain.Coffee;
import com.mogda.coffeeshop.domain.MenuItem;
import com.mogda.coffeeshop.domain.Order;
import com.mogda.coffeeshop.domain.OrderItem;
import com.mogda.coffeeshop.dto.OrderItemRequest;
import com.mogda.coffeeshop.dto.OrderRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class OrderService {

    private final MenuService menuService;
    private final ConcurrentMap<String, Order> orders = new ConcurrentHashMap<>();

    public OrderService(MenuService menuService) {
        this.menuService = menuService;
    }

    public Order placeOrder(OrderRequest request) {
        if (request == null || request.items() == null || request.items().isEmpty()) {
            throw new InvalidOrderException("Order must contain at least one item");
        }

        List<OrderItem> items = request.items().stream()
                .map(this::toOrderItem)
                .toList();

        Order order = new Order(newOrderId(), items);
        orders.put(order.getId(), order);
        return order;
    }

    public List<Order> getOrders() {
        return List.copyOf(orders.values());
    }

    public Order getOrder(String id) {
        Order order = orders.get(id);
        if (order == null) {
            throw new OrderNotFoundException(id);
        }
        return order;
    }

    public Order cancelOrder(String id) {
        Order order = getOrder(id);
        if (!order.cancel()) {
            throw new OrderNotCancellableException(id, order.getStatus());
        }
        return order;
    }

    private OrderItem toOrderItem(OrderItemRequest itemRequest) {
        if (itemRequest.quantity() < 1) {
            throw new InvalidOrderException("Quantity must be at least 1 for item: " + itemRequest.menuItemId());
        }
        MenuItem menuItem = menuService.getById(itemRequest.menuItemId());
        if (itemRequest.size() != null) {
            if (!(menuItem instanceof Coffee coffee)) {
                throw new InvalidOrderException("Only coffee can be ordered in a different size: " + itemRequest.menuItemId());
            }
            menuItem = coffee.withSize(itemRequest.size());
        }
        return new OrderItem(menuItem, itemRequest.quantity());
    }

    private String newOrderId() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
