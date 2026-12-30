# Sobre a VetAmigo

A VetAmigo é uma clínica veterinária de bairro, em São Paulo, com dois veterinários e uma recepção. Atende das 08:00 às 18:00.

## O que o sistema faz

- Guarda o cadastro dos pets e de seus tutores.
- Mostra a agenda do dia de cada veterinário.
- Permite cancelar uma consulta que ainda não começou.

A marcação de novas consultas ainda é feita num caderno da recepção.

## Vocabulário

| Termo | No código | Significado |
|---|---|---|
| Tutor | `Tutor` | Responsável pelo animal |
| Pet | `Pet` | Animal atendido |
| Veterinário | `Veterinarian` | Quem atende; tem registro no CRMV |
| Consulta / atendimento | `Appointment` | Horário reservado de um veterinário para um pet |
| Tipo de atendimento | `AppointmentType` | Vacina, consulta ou cirurgia, cada um com duração fixa |
| Agenda | `/veterinarians/{id}/agenda` | Atendimentos de um veterinário num dia, inclusive cancelados |
