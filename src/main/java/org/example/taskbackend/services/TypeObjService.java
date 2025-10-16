package org.example.taskbackend.services;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.TypeObj;
import org.example.taskbackend.repositories.TypeObjRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TypeObjService {
    private final TypeObjRepository repository;

    public List<TypeObj> findAll() {
        return repository.findAll();
    }

    public TypeObj findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public TypeObj save(TypeObj obj) {
        return repository.save(obj);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
