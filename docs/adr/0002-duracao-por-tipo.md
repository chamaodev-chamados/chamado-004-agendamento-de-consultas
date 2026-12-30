# ADR 0002: duração definida pelo tipo de atendimento

**Contexto:** a recepção não sabe estimar quanto cada atendimento vai demorar.

**Decisão:** cada `AppointmentType` tem uma duração fixa. O horário de término é calculado na criação da consulta e gravado junto com o início.

**Consequência:** mudar a duração de um tipo não altera consultas já marcadas.
