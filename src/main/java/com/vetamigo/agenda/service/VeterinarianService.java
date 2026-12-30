package com.vetamigo.agenda.service;

import com.vetamigo.agenda.entity.Veterinarian;
import com.vetamigo.agenda.exception.ResourceNotFoundException;
import com.vetamigo.agenda.repository.VeterinarianRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VeterinarianService {

    private final VeterinarianRepository veterinarianRepository;

    public VeterinarianService(VeterinarianRepository veterinarianRepository) {
        this.veterinarianRepository = veterinarianRepository;
    }

    public List<Veterinarian> findAll() {
        return veterinarianRepository.findAll();
    }

    public Veterinarian findById(Long veterinarianId) {
        return veterinarianRepository.findById(veterinarianId)
                .orElseThrow(() -> new ResourceNotFoundException("Veterinário não encontrado."));
    }
}
