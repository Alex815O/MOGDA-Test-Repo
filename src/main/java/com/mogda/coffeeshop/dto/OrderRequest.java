package com.mogda.coffeeshop.dto;

import java.util.List;

public record OrderRequest(List<OrderItemRequest> items) {
}
