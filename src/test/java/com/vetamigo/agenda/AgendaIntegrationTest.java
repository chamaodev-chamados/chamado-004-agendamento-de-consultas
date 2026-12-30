package com.vetamigo.agenda;

import com.vetamigo.agenda.entity.Appointment;
import com.vetamigo.agenda.entity.AppointmentType;
import com.vetamigo.agenda.entity.Veterinarian;
import org.junit.jupiter.api.Test;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AgendaIntegrationTest extends IntegrationTest {

    @Test
    void agenda_shouldListAppointmentsOfTheDayInOrder() throws Exception {
        Veterinarian veterinarian = newVeterinarian();
        appointmentRepository.save(new Appointment(
                veterinarian, newPet(), AppointmentType.SURGERY, NOW.withHour(15)));
        appointmentRepository.save(new Appointment(
                veterinarian, newPet(), AppointmentType.VACCINATION, NOW.withHour(13)));
        appointmentRepository.save(new Appointment(
                veterinarian, newPet(), AppointmentType.CONSULTATION, NOW.plusDays(1)));

        mockMvc.perform(get("/veterinarians/{id}/agenda", veterinarian.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].type").value("VACCINATION"))
                .andExpect(jsonPath("$[0].startsAt").value("2027-03-10T13:00:00"))
                .andExpect(jsonPath("$[0].endsAt").value("2027-03-10T13:15:00"))
                .andExpect(jsonPath("$[1].endsAt").value("2027-03-10T16:30:00"));
    }

    @Test
    void agenda_shouldReturnNotFoundForUnknownVeterinarian() throws Exception {
        mockMvc.perform(get("/veterinarians/{id}/agenda", 999999))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Veterinário não encontrado."));
    }
}
