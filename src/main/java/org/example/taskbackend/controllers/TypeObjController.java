package org.example.taskbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.TypeObj;
import org.example.taskbackend.services.TypeObjService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/type-objects")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TypeObjController {
    private final TypeObjService typeObjService;

    @GetMapping
    public List<TypeObj> getAll() {
        return typeObjService.findAll();
    }

    @GetMapping("/{id}")
    public TypeObj getById(@PathVariable Long id) {
        return typeObjService.findById(id);
    }

    @PostMapping
    public TypeObj create(@RequestBody TypeObj typeObj) {
        return typeObjService.save(typeObj);
    }

    @PutMapping("/{id}")
    public TypeObj update(@PathVariable Long id, @RequestBody TypeObj typeObj) {
        typeObj.setId(id);
        return typeObjService.save(typeObj);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        typeObjService.delete(id);
    }
}
