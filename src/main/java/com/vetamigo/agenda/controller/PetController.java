package com.vetamigo.agenda.controller;

import com.vetamigo.agenda.dto.CreatePetRequest;
import com.vetamigo.agenda.dto.PetResponse;
import com.vetamigo.agenda.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @PostMapping
    public ResponseEntity<PetResponse> register(@Valid @RequestBody CreatePetRequest request) {
        PetResponse response = PetResponse.from(
                petService.register(request.name(), request.species(), request.tutorId()));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public PetResponse get(@PathVariable Long id) {
        return PetResponse.from(petService.findById(id));
    }
}
