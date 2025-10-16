package org.example.taskbackend.services;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.SwTparMeas;
import org.example.taskbackend.repositories.SwTparMeasRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SwTparMeasService {
    private final SwTparMeasRepository repository;

    public List<SwTparMeas> findAll() {
        return repository.findAll();
    }

    public SwTparMeas findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public SwTparMeas save(SwTparMeas entity) {
        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
