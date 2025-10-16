package org.example.taskbackend.services;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.Measure;
import org.example.taskbackend.repositories.MeasureRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MeasureService {
    private final MeasureRepository repository;

    public List<Measure> findAll() {
        return repository.findAll();
    }

    public Measure findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Measure save(Measure measure) {
        return repository.save(measure);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
