package com.vetamigo.agenda.service;

import com.vetamigo.agenda.entity.Appointment;
import com.vetamigo.agenda.entity.Veterinarian;
import com.vetamigo.agenda.exception.BusinessRuleException;
import com.vetamigo.agenda.exception.ResourceNotFoundException;
import com.vetamigo.agenda.repository.AppointmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final VeterinarianService veterinarianService;
    private final Clock clock;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              VeterinarianService veterinarianService,
                              Clock clock) {
        this.appointmentRepository = appointmentRepository;
        this.veterinarianService = veterinarianService;
        this.clock = clock;
    }

    public Appointment findById(Long appointmentId) {
        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Consulta não encontrada."));
    }

    public List<Appointment> agendaOf(Long veterinarianId, LocalDate date) {
        Veterinarian veterinarian = veterinarianService.findById(veterinarianId);
        LocalDate day = date != null ? date : LocalDate.now(clock);

        return appointmentRepository.findByVeterinarianIdAndStartsAtGreaterThanEqualAndStartsAtLessThanOrderByStartsAt(
                veterinarian.getId(), day.atStartOfDay(), day.plusDays(1).atStartOfDay());
    }

    @Transactional
    public Appointment cancel(Long appointmentId) {
        Appointment appointment = findById(appointmentId);

        if (appointment.isCanceled()) {
            throw new BusinessRuleException("A consulta já está cancelada.");
        }
        if (!appointment.getStartsAt().isAfter(LocalDateTime.now(clock))) {
            throw new BusinessRuleException("Não é possível cancelar uma consulta que já começou.");
        }

        appointment.cancel();
        return appointment;
    }
}
