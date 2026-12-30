package com.vetamigo.agenda;

import com.vetamigo.agenda.entity.Tutor;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PetRegistrationIntegrationTest extends IntegrationTest {

    @Test
    void register_shouldCreatePet() throws Exception {
        Tutor tutor = tutorRepository.save(new Tutor("Tutor Teste", "(11) 90000-0000"));

        mockMvc.perform(post("/pets").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name": "Luna", "species": "Gato", "tutorId": %d}
                                """.formatted(tutor.getId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Luna"));
    }

    @Test
    void register_shouldRejectMissingName() throws Exception {
        mockMvc.perform(post("/pets").contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"species": "Gato", "tutorId": 1}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("name: é obrigatório"));
    }
}
