package com.vetamigo.agenda;

import com.vetamigo.agenda.entity.Appointment;
import com.vetamigo.agenda.entity.AppointmentStatus;
import com.vetamigo.agenda.entity.AppointmentType;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AppointmentCancellationIntegrationTest extends IntegrationTest {

    @Test
    void cancel_shouldMarkFutureAppointmentAsCanceled() throws Exception {
        Appointment appointment = appointmentRepository.save(new Appointment(
                newVeterinarian(), newPet(), AppointmentType.CONSULTATION, NOW.plusHours(1)));

        mockMvc.perform(post("/appointments/{id}/cancel", appointment.getId()))
                .andExpect(status().isOk());

        assertThat(appointmentRepository.findById(appointment.getId()).orElseThrow().getStatus())
                .isEqualTo(AppointmentStatus.CANCELED);
    }

    @Test
    void cancel_shouldRejectAppointmentThatAlreadyStarted() throws Exception {
        Appointment appointment = appointmentRepository.save(new Appointment(
                newVeterinarian(), newPet(), AppointmentType.CONSULTATION, NOW));

        mockMvc.perform(post("/appointments/{id}/cancel", appointment.getId()))
                .andExpect(status().isConflict());
    }
}
