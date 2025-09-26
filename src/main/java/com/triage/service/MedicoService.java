package com.triage.service;

import com.triage.model.Medico;
import com.triage.repository.MedicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public List<Medico> getAllMedicos() {
        return medicoRepository.findAll();
    }

    public Optional<Medico> getMedicoById(Long id) {
        return medicoRepository.findById(id);
    }

    public Medico saveMedico(Medico medico) {
        return medicoRepository.save(medico);
    }

    public Medico updateMedico(Long id, Medico medico) {
        return medicoRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(medico.getNombre());
                    existing.setApellido(medico.getApellido());
                    existing.setDni(medico.getDni());
                    existing.setCuil(medico.getCuil());
                    existing.setFechaNacimiento(medico.getFechaNacimiento());
                    existing.setTelefono(medico.getTelefono());
                    existing.setDireccion(medico.getDireccion());
                    existing.setLocalidad(medico.getLocalidad());
                    existing.setProvincia(medico.getProvincia());
                    existing.setPais(medico.getPais());
                    existing.setMatricula(medico.getMatricula());
                    existing.setEspecialdad(medico.getEspecialdad());
                    return medicoRepository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Medico no encontrado con id " + id));
    }

    public void deleteMedico(Long id) {
        medicoRepository.deleteById(id);
    }
}
