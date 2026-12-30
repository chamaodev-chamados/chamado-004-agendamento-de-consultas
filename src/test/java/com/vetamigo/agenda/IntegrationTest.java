package com.vetamigo.agenda;

import com.vetamigo.agenda.entity.Pet;
import com.vetamigo.agenda.entity.Tutor;
import com.vetamigo.agenda.entity.Veterinarian;
import com.vetamigo.agenda.repository.AppointmentRepository;
import com.vetamigo.agenda.repository.PetRepository;
import com.vetamigo.agenda.repository.TutorRepository;
import com.vetamigo.agenda.repository.VeterinarianRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;

@SpringBootTest
@AutoConfigureMockMvc
@Import(IntegrationTest.FixedClockConfig.class)
public abstract class IntegrationTest {

    /** Momento "atual" nos testes, no horário da clínica. */
    protected static final LocalDateTime NOW = LocalDateTime.of(2027, 3, 10, 12, 0);

    @TestConfiguration
    static class FixedClockConfig {

        @Bean
        @Primary
        Clock fixedClock() {
            ZoneId zone = ZoneId.of("America/Sao_Paulo");
            return Clock.fixed(NOW.atZone(zone).toInstant(), zone);
        }
    }

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected AppointmentRepository appointmentRepository;

    @Autowired
    protected VeterinarianRepository veterinarianRepository;

    @Autowired
    protected TutorRepository tutorRepository;

    @Autowired
    protected PetRepository petRepository;

    protected Veterinarian newVeterinarian() {
        return veterinarianRepository.save(new Veterinarian("Dra. Teste", "CRMV-SP 00000"));
    }

    protected Pet newPet() {
        Tutor tutor = tutorRepository.save(new Tutor("Tutor Teste", "(11) 90000-0000"));
        return petRepository.save(new Pet("Bidu", "Cachorro", tutor));
    }
}
