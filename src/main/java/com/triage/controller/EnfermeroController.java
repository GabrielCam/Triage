package com.triage.controller;

import com.triage.model.Enfermero;
import com.triage.service.EnfermeroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enfermeros")
public class EnfermeroController {

    private final EnfermeroService enfermeroService;

    public EnfermeroController(EnfermeroService enfermeroService) {
        this.enfermeroService = enfermeroService;
    }

    @GetMapping
    public List<Enfermero> getAll() {
        return enfermeroService.getAllEnfermeros();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enfermero> getById(@PathVariable Long id) {
        return enfermeroService.getEnfermeroById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Enfermero create(@RequestBody Enfermero enfermero) {
        return enfermeroService.saveEnfermero(enfermero);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enfermero> update(@PathVariable Long id, @RequestBody Enfermero enfermero) {
        try {
            return ResponseEntity.ok(enfermeroService.updateEnfermero(id, enfermero));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enfermeroService.deleteEnfermero(id);
        return ResponseEntity.noContent().build();
    }
}
