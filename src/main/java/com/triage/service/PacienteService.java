package com.triage.service;

import com.triage.dto.PacienteRequestDTO;
import com.triage.dto.PacienteResponseDTO;
import com.triage.model.ObraSocial;
import com.triage.model.Paciente;
import com.triage.repository.ObraSocialRepository;
import com.triage.repository.PacienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;
    private final ObraSocialRepository obraSocialRepository;

    public PacienteService(PacienteRepository pacienteRepository, ObraSocialRepository obraSocialRepository) {
        this.pacienteRepository = pacienteRepository;
        this.obraSocialRepository = obraSocialRepository;
    }

    public List<PacienteResponseDTO> getAllPacientes() {
        return pacienteRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public PacienteResponseDTO getPacienteById(Long id) {
        return pacienteRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));
    }

    public PacienteResponseDTO createPaciente(PacienteRequestDTO dto) {
        if (pacienteRepository.existsByDni(dto.getDni())) {
            throw new RuntimeException("Ya existe un paciente con DNI " + dto.getDni());
        }

        ObraSocial obraSocial = obraSocialRepository.findById(dto.getObraSocialId())
                .orElseThrow(() -> new RuntimeException("Obra social no encontrada"));

        Paciente paciente = new Paciente(
                dto.getCuil(),
                dto.getDni(),
                dto.getNombre(),
                dto.getApellido(),
                dto.getFechaNacimiento(),
                dto.getTelefono(),
                dto.getDireccion(),
                dto.getLocalidad(),
                dto.getProvincia(),
                dto.getPais(),
                obraSocial,
                dto.getNumeroAfiliado(),
                dto.isProvisorio()
        );

        return toResponseDTO(pacienteRepository.save(paciente));
    }

    public PacienteResponseDTO updatePaciente(Long id, PacienteRequestDTO dto) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));

        ObraSocial obraSocial = obraSocialRepository.findById(dto.getObraSocialId())
                .orElseThrow(() -> new RuntimeException("Obra social no encontrada"));

        paciente.setCuil(dto.getCuil());
        paciente.setDni(dto.getDni());
        paciente.setNombre(dto.getNombre());
        paciente.setApellido(dto.getApellido());
        paciente.setFechaNacimiento(dto.getFechaNacimiento());
        paciente.setTelefono(dto.getTelefono());
        paciente.setDireccion(dto.getDireccion());
        paciente.setLocalidad(dto.getLocalidad());
        paciente.setProvincia(dto.getProvincia());
        paciente.setPais(dto.getPais());
        paciente.setObraSocial(obraSocial);
        paciente.setNumeroAfiliado(dto.getNumeroAfiliado());
        paciente.setProvisorio(dto.isProvisorio());

        return toResponseDTO(pacienteRepository.save(paciente));
    }

    public void deletePaciente(Long id) {
        Paciente paciente = pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado con ID: " + id));
        pacienteRepository.delete(paciente);
    }

    private PacienteResponseDTO toResponseDTO(Paciente paciente) {
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.setId(paciente.getId());
        dto.setNombre(paciente.getNombre());
        dto.setApellido(paciente.getApellido());
        dto.setDni(paciente.getDni());
        dto.setFechaNacimiento(paciente.getFechaNacimiento());
        dto.setTelefono(paciente.getTelefono());
        dto.setDireccion(paciente.getDireccion());
        dto.setLocalidad(paciente.getLocalidad());
        dto.setProvincia(paciente.getProvincia());
        dto.setPais(paciente.getPais());
        dto.setObraSocialNombre(paciente.getObraSocial() != null ? paciente.getObraSocial().getDescripcion() : null);
        dto.setNumeroAfiliado(paciente.getNumeroAfiliado());
        dto.setProvisorio(paciente.isProvisorio());
        return dto;
    }
}
