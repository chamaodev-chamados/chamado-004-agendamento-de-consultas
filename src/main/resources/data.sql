INSERT INTO veterinarian (name, license_number) VALUES ('Dra. Camila Rocha', 'CRMV-SP 18234');
INSERT INTO veterinarian (name, license_number) VALUES ('Dr. Henrique Prado', 'CRMV-SP 22571');

INSERT INTO tutor (name, phone) VALUES ('Juliana Freitas', '(11) 98888-1020');
INSERT INTO tutor (name, phone) VALUES ('Marcos Aurélio', '(11) 97777-3040');

INSERT INTO pet (name, species, tutor_id) VALUES ('Thor', 'Cachorro', 1);
INSERT INTO pet (name, species, tutor_id) VALUES ('Mia', 'Gato', 1);
INSERT INTO pet (name, species, tutor_id) VALUES ('Paçoca', 'Cachorro', 2);

SET @TODAY = CAST(FORMATDATETIME(CURRENT_TIMESTAMP, 'yyyy-MM-dd', 'en', 'America/Sao_Paulo') AS TIMESTAMP);
SET @TOMORROW = DATEADD('DAY', 1, @TODAY);

INSERT INTO appointment (veterinarian_id, pet_id, type, starts_at, ends_at, status)
VALUES (1, 2, 'CONSULTATION', DATEADD('HOUR', 9, @TODAY), DATEADD('MINUTE', 570, @TODAY), 'SCHEDULED');
INSERT INTO appointment (veterinarian_id, pet_id, type, starts_at, ends_at, status)
VALUES (1, 1, 'CONSULTATION', DATEADD('HOUR', 10, @TOMORROW), DATEADD('MINUTE', 630, @TOMORROW), 'SCHEDULED');
INSERT INTO appointment (veterinarian_id, pet_id, type, starts_at, ends_at, status)
VALUES (1, 3, 'SURGERY', DATEADD('HOUR', 14, @TOMORROW), DATEADD('MINUTE', 930, @TOMORROW), 'SCHEDULED');
INSERT INTO appointment (veterinarian_id, pet_id, type, starts_at, ends_at, status)
VALUES (1, 2, 'VACCINATION', DATEADD('HOUR', 16, @TOMORROW), DATEADD('MINUTE', 975, @TOMORROW), 'CANCELED');
INSERT INTO appointment (veterinarian_id, pet_id, type, starts_at, ends_at, status)
VALUES (2, 3, 'VACCINATION', DATEADD('HOUR', 11, @TOMORROW), DATEADD('MINUTE', 675, @TOMORROW), 'SCHEDULED');
