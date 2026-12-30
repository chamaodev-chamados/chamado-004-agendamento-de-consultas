package com.vetamigo.agenda.dto;

import com.vetamigo.agenda.entity.Appointment;
import com.vetamigo.agenda.entity.AppointmentStatus;
import com.vetamigo.agenda.entity.AppointmentType;

import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        Long veterinarianId,
        String veterinarianName,
        Long petId,
        String petName,
        AppointmentType type,
        LocalDateTime startsAt,
        LocalDateTime endsAt,
        AppointmentStatus status) {

    public static AppointmentResponse from(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getVeterinarian().getId(),
                appointment.getVeterinarian().getName(),
                appointment.getPet().getId(),
                appointment.getPet().getName(),
                appointment.getType(),
                appointment.getStartsAt(),
                appointment.getEndsAt(),
                appointment.getStatus());
    }
}
