package com.triage.repository;

import com.triage.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {
    // Ejemplo: buscar médicos por especialidad
    List<Medico> findByEspecialdad(String especialdad);

    // Ejemplo: buscar médico por matrícula
    Medico findByMatricula(String matricula);
}
