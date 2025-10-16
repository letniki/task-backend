package org.example.taskbackend.services;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.SwLparTobj;
import org.example.taskbackend.repositories.SwLparTobjRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SwLparTobjService {
    private final SwLparTobjRepository repository;

    public List<SwLparTobj> findAll() {
        return repository.findAll();
    }

    public SwLparTobj findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public SwLparTobj save(SwLparTobj entity) {
        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
