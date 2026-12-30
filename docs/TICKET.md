# Chamado 004: Agendamento de consultas sem conflito de horário

| | |
|---|---|
| **ID** | 004 |
| **Tipo** | Feature |
| **Nível** | Médio |
| **Prioridade** | Alta |
| **Aberto por** | Patrícia Lemos, coordenadora da recepção |

## Contexto

Oi, time. Aqui é a Patrícia, da VetAmigo. O sistema já mostra a agenda e permite cancelar, mas **marcar** consulta a gente ainda faz no caderno, e depois alguém passa para o sistema. Semana passada o Dr. Henrique ficou com dois bichos esperando no mesmo horário, e uma tutora foi embora brava. Quero que a recepção marque direto no sistema e que ele **não deixe** marcar um veterinário em dois atendimentos ao mesmo tempo.

## Descrição

Precisamos de um endpoint para agendar:

`POST /appointments`

```json
{
  "veterinarianId": 1,
  "petId": 1,
  "type": "CONSULTATION",
  "startsAt": "2027-05-20T10:00:00"
}
```

- `startsAt` é o horário local da clínica (Brasília), sem fuso.
- `type` é um dos tipos já existentes. Cada tipo tem uma duração: `VACCINATION` 15 minutos, `CONSULTATION` 30 minutos, `SURGERY` 90 minutos.
- O atendimento ocupa o veterinário do horário de início até o horário de início mais a duração.
- Não existe grade de horários: o atendimento pode começar em qualquer minuto.

Em caso de sucesso, a resposta é **201** com a consulta criada, no mesmo formato já devolvido por `GET /appointments/{id}`.

## Critérios de aceite

- **CA-01:** um pedido válido cria a consulta com status `SCHEDULED` e `endsAt` calculado pela duração do tipo, e ela passa a aparecer na agenda do veterinário.
- **CA-02:** o agendamento é recusado (**409**) se, em qualquer momento, o veterinário precisasse estar no novo atendimento e em outro já agendado. Exemplo: com uma consulta das 10:00 às 10:30 na agenda, são recusados:
  - outra consulta às 10:00;
  - uma consulta às 09:45;
  - uma vacina às 10:10;
  - uma cirurgia às 09:00 (iria até 10:30).
- **CA-03:** atendimentos que apenas se encostam **não** são conflito. No mesmo exemplo, são aceitos uma consulta às 09:30 (termina às 10:00) e uma consulta às 10:30.
- **CA-04:** consultas canceladas não ocupam o horário.
- **CA-05:** a agenda de um veterinário não interfere na de outro: dois veterinários podem atender no mesmo horário.
- **CA-06:** não se agenda no passado: `startsAt` precisa ser **posterior** ao momento atual, no horário de Brasília. Um início igual ao momento atual é recusado (**409**).
- **CA-07:** o atendimento inteiro precisa caber no expediente, das 08:00 às 18:00 do mesmo dia. Começar às 08:00 e terminar às 18:00 é permitido; começar antes das 08:00 ou terminar depois das 18:00 é recusado (**409**). O expediente vale para todos os dias da semana.
- **CA-08:** veterinário ou pet inexistente resulta em **404**.
- **CA-09:** requisição inválida resulta em **400**. É inválido:
  - faltar qualquer um dos quatro campos;
  - `type` diferente de `"VACCINATION"`, `"CONSULTATION"` ou `"SURGERY"` (um número no lugar do nome também é inválido);
  - `startsAt` fora do formato do exemplo, inclusive quando traz indicação de fuso, como `Z` ou `-03:00`.

  Não são avaliados: horário sem segundos ou com fração de segundo, número escrito como texto em `type` (como `"1"`) e tipo errado em `vetId` ou `petId`. Trate esses casos como preferir.
- **CA-10:** quando o agendamento é recusado, nada é gravado. As respostas de erro seguem o formato de [`CONVENCOES.md`](CONVENCOES.md).
- **CA-11:** a nova funcionalidade possui testes automatizados, cobrindo os casos aceitos e os recusados.

## Fora de escopo

- Remarcar consultas e mudar o cancelamento ou a consulta de agenda.
- Conflito de horário do pet ou uso de salas: o foco é a agenda do veterinário.
- **Limitação conhecida:** duas requisições simultâneas para o mesmo horário ainda podem ser aceitas as duas. Tratar esse caso não faz parte deste chamado.
- Feriados, horário de almoço e escala por veterinário.

## Restrições

- Não quebre os testes existentes, nem os apague ou enfraqueça.
- Use o `Clock` injetado para saber o momento atual. Não use a data da máquina diretamente.
- Não troque o banco de dados nem as versões das dependências.
- Prazo fictício: a Patrícia quer aposentar o caderno até o fim do mês.

<details>
<summary>Precisa de uma pista?</summary>

Antes de programar, desenhe uma linha do tempo com uma consulta marcada e vá posicionando um novo atendimento em todos os lugares possíveis em relação a ela, variando também a duração. Marque quais você aceitaria. Transforme esse desenho em testes e só então escreva o código. Para as convenções de entrada e erro, veja como o cadastro de pets é feito.

</details>
