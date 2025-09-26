package com.triage.repository;

import com.triage.model.ObraSocial;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ObraSocialRepository extends JpaRepository<ObraSocial, Long> {
    Optional <ObraSocial> findById(Long obraSocialId);
}
