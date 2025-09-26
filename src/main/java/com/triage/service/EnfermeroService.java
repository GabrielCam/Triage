package com.triage.service;

import com.triage.model.Enfermero;
import com.triage.repository.EnfermeroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnfermeroService {

    private final EnfermeroRepository enfermeroRepository;

    public EnfermeroService(EnfermeroRepository enfermeroRepository) {
        this.enfermeroRepository = enfermeroRepository;
    }

    public List<Enfermero> getAllEnfermeros() {
        return enfermeroRepository.findAll();
    }

    public Optional<Enfermero> getEnfermeroById(Long id) {
        return enfermeroRepository.findById(id);
    }

    public Enfermero saveEnfermero(Enfermero enfermero) {
        return enfermeroRepository.save(enfermero);
    }

    public Enfermero updateEnfermero(Long id, Enfermero enfermero) {
        return enfermeroRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(enfermero.getNombre());
                    existing.setApellido(enfermero.getApellido());
                    existing.setDni(enfermero.getDni());
                    existing.setCuil(enfermero.getCuil());
                    existing.setFechaNacimiento(enfermero.getFechaNacimiento());
                    existing.setTelefono(enfermero.getTelefono());
                    existing.setDireccion(enfermero.getDireccion());
                    existing.setLocalidad(enfermero.getLocalidad());
                    existing.setProvincia(enfermero.getProvincia());
                    existing.setPais(enfermero.getPais());
                    existing.setMatricula(enfermero.getMatricula());
                    return enfermeroRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Enfermero no encontrado con id " + id));
    }

    public void deleteEnfermero(Long id) {
        enfermeroRepository.deleteById(id);
    }
}
