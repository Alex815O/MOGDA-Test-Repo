package com.mogda.coffeeshop.service;

import com.mogda.coffeeshop.domain.Coffee;
import com.mogda.coffeeshop.domain.MenuItem;
import com.mogda.coffeeshop.domain.Pastry;
import com.mogda.coffeeshop.domain.Size;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class MenuService {

    private final Map<String, MenuItem> menuById;

    public MenuService() {
        List<MenuItem> menu = List.of(
                new Coffee("coffee-espresso", "Espresso", "Single shot of rich espresso", new BigDecimal("2.50"), Size.SMALL),
                new Coffee("coffee-cappuccino", "Cappuccino", "Espresso with steamed milk and foam", new BigDecimal("3.50"), Size.MEDIUM),
                new Coffee("coffee-latte", "Caffe Latte", "Espresso with plenty of steamed milk", new BigDecimal("3.80"), Size.MEDIUM),
                new Coffee("coffee-mocha", "Mocha", "Espresso with chocolate and steamed milk", new BigDecimal("4.00"), Size.LARGE),
                new Pastry("pastry-croissant", "Butter Croissant", "Flaky, buttery croissant", new BigDecimal("2.80")),
                new Pastry("pastry-muffin", "Blueberry Muffin", "Muffin with blueberries", new BigDecimal("3.20"))
        );
        this.menuById = menu.stream().collect(Collectors.toMap(MenuItem::getId, Function.identity()));
    }

    public List<MenuItem> getMenu() {
        return List.copyOf(menuById.values());
    }

    public MenuItem getById(String id) {
        MenuItem item = menuById.get(id);
        if (item == null) {
            throw new MenuItemNotFoundException(id);
        }
        return item;
    }
}
