package com.vetamigo.agenda.service;

import com.vetamigo.agenda.entity.Pet;
import com.vetamigo.agenda.entity.Tutor;
import com.vetamigo.agenda.exception.ResourceNotFoundException;
import com.vetamigo.agenda.repository.PetRepository;
import com.vetamigo.agenda.repository.TutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PetService {

    private final PetRepository petRepository;
    private final TutorRepository tutorRepository;

    public PetService(PetRepository petRepository, TutorRepository tutorRepository) {
        this.petRepository = petRepository;
        this.tutorRepository = tutorRepository;
    }

    @Transactional
    public Pet register(String name, String species, Long tutorId) {
        Tutor tutor = tutorRepository.findById(tutorId)
                .orElseThrow(() -> new ResourceNotFoundException("Tutor não encontrado."));
        return petRepository.save(new Pet(name, species, tutor));
    }

    public Pet findById(Long petId) {
        return petRepository.findById(petId)
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado."));
    }
}
