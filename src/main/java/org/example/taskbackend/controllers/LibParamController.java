package org.example.taskbackend.controllers;

import lombok.RequiredArgsConstructor;
import org.example.taskbackend.entity.LibParam;
import org.example.taskbackend.services.LibParamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lib-params")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class LibParamController {
    private final LibParamService libParamService;

    @GetMapping
    public List<LibParam> getAll() {
        return libParamService.findAll();
    }

    @GetMapping("/{id}")
    public LibParam getById(@PathVariable Long id) {
        return libParamService.findById(id);
    }

    @PostMapping
    public LibParam create(@RequestBody LibParam libParam) {
        return libParamService.save(libParam);
    }

    @PutMapping("/{id}")
    public LibParam update(@PathVariable Long id, @RequestBody LibParam libParam) {
        libParam.setId(id);
        return libParamService.save(libParam);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        libParamService.delete(id);
    }
}
