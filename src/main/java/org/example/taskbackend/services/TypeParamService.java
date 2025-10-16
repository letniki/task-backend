package org.example.taskbackend.services;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.TypeParam;
import org.example.taskbackend.repositories.TypeParamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TypeParamService {
    private final TypeParamRepository repository;

    public List<TypeParam> findAll() {
        return repository.findAll();
    }

    public TypeParam save(TypeParam param) {
        return repository.save(param);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
