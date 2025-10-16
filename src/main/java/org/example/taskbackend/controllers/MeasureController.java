package org.example.taskbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.Measure;
import org.example.taskbackend.services.MeasureService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/measures")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MeasureController {
    private final MeasureService measureService;

    @GetMapping
    public List<Measure> getAll() {
        return measureService.findAll();
    }

    @GetMapping("/{id}")
    public Measure getById(@PathVariable Long id) {
        return measureService.findById(id);
    }

    @PostMapping
    public Measure create(@RequestBody Measure measure) {
        return measureService.save(measure);
    }

    @PutMapping("/{id}")
    public Measure update(@PathVariable Long id, @RequestBody Measure measure) {
        measure.setId(id);
        return measureService.save(measure);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        measureService.delete(id);
    }
}
