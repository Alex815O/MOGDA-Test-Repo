package com.mogda.coffeeshop.web;

import com.mogda.coffeeshop.domain.MenuItem;
import com.mogda.coffeeshop.service.MenuService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @GetMapping
    public List<MenuItem> getMenu() {
        return menuService.getMenu();
    }

    @GetMapping("/{id}")
    public MenuItem getMenuItem(@PathVariable String id) {
        return menuService.getById(id);
    }
}
