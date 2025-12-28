 USE databasebd;
 
 INSERT INTO Città (ID_Città, Nome, Regione, Nazione) VALUES
(1, 'Roma',    'Lazio',     'Italia'),
(2, 'Milano',  'Lombardia', 'Italia'),
(3, 'Firenze', 'Toscana',   'Italia');

-- Lingue
INSERT INTO Lingua (Tipo_Lingua) VALUES
('Italiano'),
('Inglese'),
('Francese');

-- Badge
INSERT INTO Badge (Descrizione, Categoria) VALUES
('Pulizia impeccabile',                'Pulizia'),
('Esperienze di alta qualità',         'Qualità complessiva'),
('Annunci sempre accurati',            'Precisione annuncio'),
('Host sempre disponibile e reattivo', 'Disponibilità Host');

-- Servizi
INSERT INTO Servizio (Nome_servizio, Tipo) VALUES
('Wi-Fi',            'Servizio base'),
('Colazione',        'Ristorazione'),
('Parcheggio',       'Servizio base'),
('Navetta aeroporto','Trasporti');

-- Agenzie
INSERT INTO Agenzia (Nome_Agenzia, Numero_civico, Via, Città) VALUES
('TravelRoma', '10', 'Via del Corso',       'Roma'),
('MilanoTour', '25', 'Corso Buenos Aires', 'Milano');

-- Utenti (iniziali)
INSERT INTO Utente (Email, Nome, Cognome, Nazionalità, Bio) VALUES
('mario.rossi@example.com',  'Mario',  'Rossi',  'Italiana',
 'Amante dei viaggi in città d\'arte.'),
('anna.bianchi@example.com', 'Anna',   'Bianchi','Italiana',
 'Preferisce alloggi pet-friendly.'),
('john.smith@example.com',   'John',   'Smith',  'Britannica',
 'In Italia per lavoro e turismo.');

-- Utenti aggiuntivi
INSERT INTO Utente (Email, Nome, Cognome, Nazionalità, Bio) VALUES
('laura.verdi@example.com',  'Laura',  'Verdi',  'Italiana',
 'Studentessa che cerca alloggi economici vicino al centro.'),
('pierre.dupond@example.com','Pierre', 'Dupond', 'Francese',
 'In visita in Italia per turismo enogastronomico.');

-- Host
INSERT INTO Host (Email, Tasso_Risposta, Nazionalità, Badge_Virtuali, Nome_Agenzia, Tipo_host) VALUES
('host.luca@example.com',   95.5, 'Italiana',  NULL, 'TravelRoma', 'Professionista'),
('host.sara@example.com',   88.0, 'Italiana',  NULL, 'MilanoTour','Professionista'),
('host.giulia@example.com', 92.0, 'Italiana',  2,    NULL,        'Privato'),
('host.marco@example.com',  90.0, 'Italiana',  1,    NULL,        'Privato'),
('host.elena@example.com',  97.0, 'Italiana',  NULL, 'TravelRoma', 'Professionista');

-- Esperienze
INSERT INTO Esperienza (ID_Esperienza, Nome, Prezzo_Unitario, Data_esperienza,
                        Descrizione, Max_Partecipanti, Tipo_Esperienza,
                        Nome_Agenzia, Email) VALUES
('EXP01', 'Tour Colosseo',        49.90, '2026-04-15',
 'Visita guidata al Colosseo con accesso prioritario.', 20, 'Tour Guidati',
 'TravelRoma', 'mario.rossi@example.com'),
('EXP02', 'Degustazione vini',    59.00, '2026-05-10',
 'Degustazione di vini toscani in centro a Firenze.', 12, 'Corsi',
 'TravelRoma', 'anna.bianchi@example.com'),
('EXP03', 'Street art a Milano',  39.00, '2026-06-05',
 'Passeggiata tra i murales e le installazioni urbane.', 15, 'Tour Guidati',
 'MilanoTour', 'john.smith@example.com'),
('EXP04', 'Passeggiata serale a Trastevere', 35.00, '2026-07-10',
 'Tour serale tra vicoli e locali tipici di Trastevere.', 15, 'Tour Guidati',
 'TravelRoma', 'laura.verdi@example.com'),
('EXP05', 'Workshop di fotografia urbana', 70.00, '2026-08-02',
 'Corso pratico di fotografia nelle strade di Milano.', 10, 'Corsi',
 'MilanoTour', 'pierre.dupond@example.com');

-- Alloggi
INSERT INTO Alloggio (ID_Alloggio, Metri_Quadri, Nome, Via, Numero_civico,
                      Tipo_Alloggio, Max_Ospiti, Costo, Descrizione, Foto,
                      Utenze, Animali, Bagno_Privato, Genere_Specifico,
                      Locali, Piani, Giardino, ID_Città, Email_Host) VALUES
(1, 45.00, 'B&B Centro Storico', 'Via dei Fori Imperiali', '5',
 'Appartamento', 3, 120.00,
 'Accogliente appartamento a due passi dal Colosseo.',
 'foto1.jpg', 1, 1, 1, NULL, 2, 1, NULL, 1, 'host.luca@example.com'),
(2, 30.00, 'Monolocale Duomo', 'Via Torino', '18',
 'Camera Singola', 2, 95.00,
 'Monolocale moderno a pochi metri dal Duomo.',
 'foto2.jpg', NULL, NULL, 1, 'Donna', NULL, NULL, NULL, 2, 'host.sara@example.com'),
(3, 60.00, 'Casa con giardino', 'Via Appia Antica', '210',
 'Villa', 4, 150.00,
 'Casa indipendente con ampio giardino, ideale per famiglie.',
 'foto3.jpg', 1, 1, 1, NULL, 3, 1, 1, 1, 'host.giulia@example.com'),
(4, 25.00, 'Stanza singola vicino al Colosseo', 'Via Cavour', '32',
 'Camera Singola', 1, 65.00,
 'Stanza semplice ma luminosa a pochi minuti dal Colosseo.',
 'foto4.jpg', NULL, NULL, 1, 'Uomo', NULL, NULL, NULL, 1, 'host.marco@example.com'),
(5, 80.00, 'Attico vista Duomo', 'Via Mazzini', '7',
 'Appartamento', 5, 210.00,
 'Ampio attico con terrazza panoramica sul Duomo di Milano.',
 'foto5.jpg', 1, 0, 1, NULL, 4, 2, NULL, 2, 'host.elena@example.com');

-- Recapiti utenti
INSERT INTO Recapiti_Utente (Email, Numero_Utente, Nome_Contatto) VALUES
('mario.rossi@example.com', 3391234567, 'Cellulare Mario'),
('anna.bianchi@example.com',3337654321, 'Cellulare Anna'),
('john.smith@example.com',  3401112233, 'Cellulare John'),
('laura.verdi@example.com', 3475556677, 'Cellulare Laura'),
('pierre.dupond@example.com',3209988776,'Cellulare Pierre');

-- Recapiti agenzie
INSERT INTO Recapiti_Agenzia (Nome_Agenzia, Numero_Agenzia, Nome_Recapito) VALUES
('TravelRoma', 0644123456, 'Centralino'),
('MilanoTour', 0270123456, 'Ufficio'),
('TravelRoma', 0644987654, 'Ufficio prenotazioni');

-- Conoscenza lingue
INSERT INTO Conoscenza (Email, Tipo_Lingua) VALUES
('host.luca@example.com',   'Italiano'),
('host.luca@example.com',   'Inglese'),
('host.sara@example.com',   'Italiano'),
('host.sara@example.com',   'Inglese'),
('host.giulia@example.com', 'Italiano'),
('host.marco@example.com',  'Italiano'),
('host.elena@example.com',  'Italiano'),
('host.elena@example.com',  'Inglese'),
('host.elena@example.com',  'Francese');

-- Ottenimento badge
INSERT INTO Ottenimento (Data_Ottenimento, Categoria, Email) VALUES
('2025-12-01', 'Pulizia',             'host.luca@example.com'),
('2026-01-10', 'Disponibilità Host',  'host.luca@example.com'),
('2026-02-05', 'Qualità complessiva', 'host.sara@example.com'),
('2026-03-15', 'Pulizia',             'host.sara@example.com'),
('2026-04-01', 'Precisione annuncio', 'host.elena@example.com');

-- Prenotazioni
INSERT INTO Prenotazione (ID_Prenotazione, Data_Inizio, Data_Fine,
                          Ospiti, Sconto, Costo_Totale,
                          ID_Alloggio, Email) VALUES
('PRN001', '2026-04-14', '2026-04-17', 2, 10.00, 324.00, 1, 'mario.rossi@example.com'),
('PRN002', '2026-05-09', '2026-05-11', 1, 0.00,  190.00, 2, 'anna.bianchi@example.com'),
('PRN003', '2026-06-04', '2026-06-07', 3, 5.00,  427.50, 3, 'john.smith@example.com'),
('PRN004', '2026-07-09', '2026-07-12', 1, 0.00,  195.00, 4, 'laura.verdi@example.com'),
('PRN005', '2026-08-01', '2026-08-05', 2, 15.00, 714.00, 5, 'pierre.dupond@example.com');

-- Recensioni
INSERT INTO Recensione (Descrizione, Data_rilascio,
                        Qualità_complessiva, Pulizia,
                        Precisione_Annuncio, Disponibilità_Host,
                        ID_Prenotazione) VALUES
('Alloggio pulito e posizione perfetta.', '2026-04-18',
 5, 5, 5, 5, 'PRN001'),
('Camera piccola ma molto comoda.', '2026-05-12',
 4, 4, 4, 5, 'PRN002'),
('Stanza essenziale ma in posizione super centrale.', '2026-07-13',
 4, 4, 5, 5, 'PRN004'),
('Attico spettacolare con vista incredibile.', '2026-08-06',
 5, 5, 5, 4, 'PRN005');

-- Acquisti esperienze
INSERT INTO Acquisto (Data_Acquisto, Email, ID_Esperienza) VALUES
('2026-03-20', 'mario.rossi@example.com',  'EXP01'),
('2026-04-20', 'anna.bianchi@example.com', 'EXP02'),
('2026-05-20', 'john.smith@example.com',   'EXP03'),
('2026-07-01', 'laura.verdi@example.com',  'EXP04'),
('2026-08-01', 'pierre.dupond@example.com','EXP05');

-- Punti di interesse
INSERT INTO Punti_di_interesse (Nome, Tipo, ID_Città) VALUES
('Colosseo',          'Monumento storico', 1),
('Duomo di Milano',   'Cattedrale',        2),
('Ponte Vecchio',     'Monumento storico', 3),
('Fori Imperiali',    'Area archeologica', 1),
('Castello Sforzesco','Castello',          2),
('Galleria degli Uffizi','Museo',          3);

-- Fornitura servizi
INSERT INTO Fornitura (ID_Alloggio, Nome_servizio) VALUES
(1, 'Wi-Fi'),
(1, 'Colazione'),
(2, 'Wi-Fi'),
(3, 'Wi-Fi'),
(3, 'Parcheggio'),
(4, 'Wi-Fi'),
(4, 'Colazione'),
(5, 'Wi-Fi'),
(5, 'Parcheggio');

