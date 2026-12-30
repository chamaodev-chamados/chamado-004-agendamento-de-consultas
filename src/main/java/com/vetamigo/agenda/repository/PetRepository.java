package com.vetamigo.agenda.repository;

import com.vetamigo.agenda.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {
}
