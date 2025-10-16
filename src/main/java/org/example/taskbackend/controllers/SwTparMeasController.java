package org.example.taskbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.SwTparMeas;
import org.example.taskbackend.services.SwTparMeasService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sw-tpar-meas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SwTparMeasController {
    private final SwTparMeasService service;

    @GetMapping
    public List<SwTparMeas> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public SwTparMeas getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public SwTparMeas create(@RequestBody SwTparMeas entity) {
        return service.save(entity);
    }

    @PutMapping("/{id}")
    public SwTparMeas update(@PathVariable Long id, @RequestBody SwTparMeas entity) {
        entity.setId(id);
        return service.save(entity);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
