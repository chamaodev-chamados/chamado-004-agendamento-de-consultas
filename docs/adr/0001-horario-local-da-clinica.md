# ADR 0001: horários no fuso da clínica

**Contexto:** a VetAmigo tem uma única unidade, e a recepção pensa em "quinta às 10:00", não em UTC.

**Decisão:** os horários das consultas são gravados e expostos como `LocalDateTime` no horário de Brasília. O momento atual vem de um `Clock` configurado com `America/Sao_Paulo`, independente do fuso do servidor.

**Consequência:** a API não recebe fuso. Se a clínica abrir uma unidade em outro fuso, essa decisão precisa ser revista.
