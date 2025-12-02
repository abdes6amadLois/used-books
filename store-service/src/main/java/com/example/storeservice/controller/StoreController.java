package com.example.storeservice.controller;

import com.example.storeservice.model.Store;
import com.example.storeservice.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stores")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService service;

    @PostMapping
    public Store create(@RequestBody Store store) {
        return service.add(store);
    }

    @GetMapping
    public List<Store> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Store update(@PathVariable Long id, @RequestBody Store store) {
        return service.update(id, store);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
