package com.mogda.coffeeshop.service;

import com.mogda.coffeeshop.domain.Order;
import com.mogda.coffeeshop.domain.OrderStatus;
import com.mogda.coffeeshop.domain.Size;
import com.mogda.coffeeshop.dto.OrderItemRequest;
import com.mogda.coffeeshop.dto.OrderRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(new MenuService());
    }

    @Test
    void placeOrderComputesTotalFromMenuPrices() {
        Order order = orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("coffee-latte", 2),
                new OrderItemRequest("pastry-croissant", 1)
        )));

        assertThat(order.getId()).startsWith("ORD-");
        assertThat(order.getStatus()).isEqualTo(OrderStatus.RECEIVED);
        assertThat(order.getItems()).hasSize(2);
        assertThat(order.getTotal()).isEqualByComparingTo(new BigDecimal("10.40"));
    }

    @Test
    void placeOrderAppliesSizeOverrideForCoffee() {
        Order order = orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("coffee-latte", 1, Size.LARGE)
        )));

        assertThat(order.getItems().get(0).getUnitPrice()).isEqualByComparingTo(new BigDecimal("4.75"));
        assertThat(order.getTotal()).isEqualByComparingTo(new BigDecimal("4.75"));
    }

    @Test
    void placeOrderRejectsSizeOverrideForNonCoffee() {
        assertThatThrownBy(() -> orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("pastry-croissant", 1, Size.LARGE)
        )))).isInstanceOf(InvalidOrderException.class);
    }

    @Test
    void placeOrderRejectsEmptyOrder() {
        assertThatThrownBy(() -> orderService.placeOrder(new OrderRequest(List.of())))
                .isInstanceOf(InvalidOrderException.class);
    }

    @Test
    void placeOrderRejectsNonPositiveQuantity() {
        assertThatThrownBy(() -> orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("coffee-latte", 0)
        )))).isInstanceOf(InvalidOrderException.class);
    }

    @Test
    void placeOrderRejectsUnknownMenuItem() {
        assertThatThrownBy(() -> orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("coffee-does-not-exist", 1)
        )))).isInstanceOf(MenuItemNotFoundException.class);
    }

    @Test
    void cancelOrderTransitionsToCancelled() {
        Order order = orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("coffee-espresso", 1)
        )));

        Order cancelled = orderService.cancelOrder(order.getId());

        assertThat(cancelled.getStatus()).isEqualTo(OrderStatus.CANCELLED);
        assertThat(orderService.getOrder(order.getId()).getStatus()).isEqualTo(OrderStatus.CANCELLED);
    }

    @Test
    void cancellingTwiceFails() {
        Order order = orderService.placeOrder(new OrderRequest(List.of(
                new OrderItemRequest("coffee-espresso", 1)
        )));
        orderService.cancelOrder(order.getId());

        assertThatThrownBy(() -> orderService.cancelOrder(order.getId()))
                .isInstanceOf(OrderNotCancellableException.class);
    }

    @Test
    void getUnknownOrderThrows() {
        assertThatThrownBy(() -> orderService.getOrder("ORD-XXXXXXXX"))
                .isInstanceOf(OrderNotFoundException.class);
    }
}
