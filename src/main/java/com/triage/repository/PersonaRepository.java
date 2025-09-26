package com.triage.repository;

import com.triage.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Long> {
    // Ejemplo: buscar por DNI
    Persona findByDni(String dni);
}
