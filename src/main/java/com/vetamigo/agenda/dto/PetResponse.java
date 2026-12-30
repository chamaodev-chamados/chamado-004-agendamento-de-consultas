package com.vetamigo.agenda.dto;

import com.vetamigo.agenda.entity.Pet;

public record PetResponse(Long id, String name, String species, String tutorName) {

    public static PetResponse from(Pet pet) {
        return new PetResponse(pet.getId(), pet.getName(), pet.getSpecies(), pet.getTutor().getName());
    }
}
