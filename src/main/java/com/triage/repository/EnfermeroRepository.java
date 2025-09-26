package com.triage.repository;

import com.triage.model.Enfermero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnfermeroRepository extends JpaRepository<Enfermero, Long> {
    // Ejemplo: buscar enfermero por matrícula
    Enfermero findByMatricula(String matricula);
}
