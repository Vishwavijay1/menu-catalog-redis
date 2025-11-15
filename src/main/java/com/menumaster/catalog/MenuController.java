package com.menumaster.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/menu")
public class MenuController {

    @Autowired
    private MenuService service;

    @PostMapping
    public Menu addMenu(@RequestBody Menu menu) {
        return service.saveMenu(menu);
    }

    @GetMapping
    public List<Menu> getMenus() {
        return service.getAllMenus();
    }

    @GetMapping("/{id}")
    public Menu getMenu(@PathVariable Long id) {
        return service.getMenuById(id);
    }
}