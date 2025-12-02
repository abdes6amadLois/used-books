package com.example.storeservice.service;

import com.example.storeservice.model.Store;
import com.example.storeservice.repository.StoreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoreService {
    private final StoreRepository repository;

    public Store add(Store store) {
        return repository.save(store);
    }

    public List<Store> getAll() {
        return repository.findAll();
    }

    public Store update(Long id, Store newStore) {
        Store store = repository.findById(id).orElseThrow();
        store.setName(newStore.getName());
        store.setLocation(newStore.getLocation());
        return repository.save(store);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
