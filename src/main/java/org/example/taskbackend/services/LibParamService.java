package org.example.taskbackend.services;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.LibParam;
import org.example.taskbackend.repositories.LibParamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibParamService {
    private final LibParamRepository repository;

    public List<LibParam> findAll() {
        return repository.findAll();
    }

    public LibParam findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public LibParam save(LibParam libParam) {
        return repository.save(libParam);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}