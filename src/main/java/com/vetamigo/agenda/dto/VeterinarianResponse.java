package com.vetamigo.agenda.dto;

import com.vetamigo.agenda.entity.Veterinarian;

public record VeterinarianResponse(Long id, String name, String licenseNumber) {

    public static VeterinarianResponse from(Veterinarian veterinarian) {
        return new VeterinarianResponse(veterinarian.getId(), veterinarian.getName(), veterinarian.getLicenseNumber());
    }
}
