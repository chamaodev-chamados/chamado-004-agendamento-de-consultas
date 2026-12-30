package com.vetamigo.agenda.controller;

import com.vetamigo.agenda.dto.AppointmentResponse;
import com.vetamigo.agenda.dto.VeterinarianResponse;
import com.vetamigo.agenda.service.AppointmentService;
import com.vetamigo.agenda.service.VeterinarianService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/veterinarians")
public class VeterinarianController {

    private final VeterinarianService veterinarianService;
    private final AppointmentService appointmentService;

    public VeterinarianController(VeterinarianService veterinarianService, AppointmentService appointmentService) {
        this.veterinarianService = veterinarianService;
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<VeterinarianResponse> list() {
        return veterinarianService.findAll().stream().map(VeterinarianResponse::from).toList();
    }

    @GetMapping("/{id}/agenda")
    public List<AppointmentResponse> agenda(
            @PathVariable Long id,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return appointmentService.agendaOf(id, date).stream().map(AppointmentResponse::from).toList();
    }
}
