package com.vetamigo.agenda.entity;

import java.time.Duration;

public enum AppointmentType {

    VACCINATION(Duration.ofMinutes(15)),
    CONSULTATION(Duration.ofMinutes(30)),
    SURGERY(Duration.ofMinutes(90));

    private final Duration duration;

    AppointmentType(Duration duration) {
        this.duration = duration;
    }

    public Duration getDuration() {
        return duration;
    }
}
