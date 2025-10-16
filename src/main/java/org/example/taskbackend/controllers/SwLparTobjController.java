package org.example.taskbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.SwLparTobj;
import org.example.taskbackend.services.SwLparTobjService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sw-lpar-tobj")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SwLparTobjController {
    private final SwLparTobjService service;

    @GetMapping
    public List<SwLparTobj> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SwLparTobj getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public SwLparTobj create(@RequestBody SwLparTobj entity) {
        return service.save(entity);
    }

    @PutMapping("/{id}")
    public SwLparTobj update(@PathVariable Long id, @RequestBody SwLparTobj entity) {
        entity.setId(id);
        return service.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
