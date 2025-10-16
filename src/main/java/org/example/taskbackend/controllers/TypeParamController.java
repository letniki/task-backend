package org.example.taskbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.TypeParam;
import org.example.taskbackend.services.TypeParamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-params")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TypeParamController {
    private final TypeParamService typeParamService;

    @GetMapping
    public List<TypeParam> getAll() {
        return typeParamService.findAll();
    }

    @PostMapping
    public TypeParam create(@RequestBody TypeParam param) {
        return typeParamService.save(param);
    }

    @PutMapping("/{id}")
    public TypeParam update(@PathVariable Long id, @RequestBody TypeParam param) {
        param.setId(id);
        return typeParamService.save(param);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        typeParamService.delete(id);
    }
}
