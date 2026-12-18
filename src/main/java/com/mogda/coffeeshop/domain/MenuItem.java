package com.mogda.coffeeshop.domain;

import java.math.BigDecimal;

public interface MenuItem {

    String getId();

    String getName();

    String getDescription();

    BigDecimal getPrice();
}
