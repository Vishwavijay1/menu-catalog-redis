package com.menumaster.catalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MenuService {

    @Autowired
    private MenuRepository repository;

    // 1. SAVE: When we add a new item, we don't need to cache it immediately,
    // but we should clear the "all_menus" cache so the list updates.
    @CacheEvict(value = "all_menus", allEntries = true)
    public Menu saveMenu(Menu menu) {
        return repository.save(menu);
    }

    // 2. GET ALL: This is the heavy read operation.
    // logic: "If 'all_menus' is in Redis, return it. If not, run this function, save to Redis, return it."
    @Cacheable(value = "all_menus")
    public List<Menu> getAllMenus() {
        System.out.println("Fetching from Database..."); // Print this to prove when we hit the DB!
        simulateSlowNetwork(); // Fake delay to show speed difference
        return repository.findAll();
    }

    // 3. GET ONE: Cache individual items by their ID
    @Cacheable(value = "menu_item", key = "#id")
    public Menu getMenuById(Long id) {
        System.out.println("Fetching Item " + id + " from Database...");
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));
    }

    // Helper to fake a slow database
    private void simulateSlowNetwork() {
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }
    }
}