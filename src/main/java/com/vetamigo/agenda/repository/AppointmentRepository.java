package com.vetamigo.agenda.repository;

import com.vetamigo.agenda.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByVeterinarianIdAndStartsAtGreaterThanEqualAndStartsAtLessThanOrderByStartsAt(
            Long veterinarianId, LocalDateTime from, LocalDateTime to);
}
