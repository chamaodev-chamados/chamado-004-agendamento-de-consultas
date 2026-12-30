# Arquitetura

Aplicação Spring Boot em camadas, pacote base `com.vetamigo.agenda`.

| Pacote | Responsabilidade |
|---|---|
| `controller` | Recebe as requisições e devolve DTOs |
| `service` | Regras de negócio e transações |
| `repository` | Acesso ao banco com Spring Data JPA |
| `entity` | Entidades e enums do domínio |
| `dto` | Formatos de entrada e saída da API |
| `exception` | Exceções de negócio e o tratamento de erros |
| `config` | Configuração (o `Clock` com o fuso da clínica) |

## Endpoints

| Método e rota | O que faz |
|---|---|
| `GET /veterinarians` | Lista os veterinários |
| `GET /veterinarians/{id}/agenda?date=AAAA-MM-DD` | Agenda do dia (sem `date`, o dia de hoje) |
| `GET /appointments/{id}` | Detalhe de uma consulta |
| `POST /appointments/{id}/cancel` | Cancela uma consulta futura |
| `GET /pets/{id}` | Detalhe de um pet |
| `POST /pets` | Cadastra um pet |

## Fluxo de uma requisição (cancelamento)

1. `AppointmentController` recebe `POST /appointments/{id}/cancel`.
2. `AppointmentService.cancel` busca a consulta, confere as regras usando o `Clock` e muda o status, dentro de uma transação.
3. O controller converte a entidade em `AppointmentResponse`.
4. Se uma regra falhar, o `GlobalExceptionHandler` monta a resposta de erro.

## Modelo de dados

```
TUTOR 1 ──── N PET 1 ──── N APPOINTMENT N ──── 1 VETERINARIAN

APPOINTMENT: id, veterinarian_id, pet_id, type, starts_at, ends_at, status
```

## Testes

Os testes de integração estendem `IntegrationTest`, que sobe a aplicação com `MockMvc` e um relógio fixo em **2027-03-10 12:00** (horário de Brasília). Cada teste cria os próprios veterinários e pets.
