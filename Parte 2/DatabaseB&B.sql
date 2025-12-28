CREATE DATABASE IF NOT EXISTS databasebd;
USE databasebd;

DROP TABLE IF EXISTS Fornitura;
DROP TABLE IF EXISTS Punti_di_interesse;
DROP TABLE IF EXISTS Acquisto;
DROP TABLE IF EXISTS Recensione;
DROP TABLE IF EXISTS Prenotazione;
DROP TABLE IF EXISTS Alloggio;
DROP TABLE IF EXISTS Conoscenza;
DROP TABLE IF EXISTS Ottenimento;
DROP TABLE IF EXISTS Host;
DROP TABLE IF EXISTS Esperienza;
DROP TABLE IF EXISTS Recapiti_Agenzia;
DROP TABLE IF EXISTS Recapiti_Utente;
DROP TABLE IF EXISTS Servizio;
DROP TABLE IF EXISTS Badge;
DROP TABLE IF EXISTS Lingua;
DROP TABLE IF EXISTS Agenzia;
DROP TABLE IF EXISTS Utente;
DROP TABLE IF EXISTS Città;

CREATE TABLE Lingua(

Tipo_Lingua varchar(40) PRIMARY KEY
);

CREATE TABLE Badge(

Descrizione varchar(300) NOT NULL,
Categoria varchar(50) PRIMARY KEY,
CONSTRAINT chk_Categoria CHECK (Categoria IN ('Pulizia', 'Qualità complessiva', 'Precisione annuncio', 'Disponibilità Host'))
);

CREATE TABLE Città(

ID_Città int(5) PRIMARY KEY,
Nome varchar(40) NOT NULL,
Regione varchar(40) NOT NULL,
Nazione varchar(40) NOT NULL
);

CREATE TABLE Servizio(

Nome_servizio varchar(50) PRIMARY KEY,
Tipo varchar(50) NOT NULL
);

CREATE TABLE Agenzia(

Nome_Agenzia varchar(30) PRIMARY KEY,
Numero_civico varchar(4) NOT NULL,
Via varchar(40) NOT NULL,
Città varchar(30) NOT NULL
);

CREATE TABLE Utente(

Email varchar(50) PRIMARY KEY,
Nome varchar(30) NOT NULL,
Cognome varchar(30) NOT NULL,
Nazionalità varchar (20) NOT NULL,
Bio varchar(200) NULL
);

CREATE TABLE Host(

Email varchar(50) PRIMARY KEY,
Tasso_Risposta decimal(5,2) NOT NULL,
Nazionalità varchar(40) NOT NULL,
Badge_Virtuali int NULL,
Nome_Agenzia varchar(40) NULL,
CONSTRAINT fk_Host_nome_agenzia FOREIGN KEY (Nome_Agenzia) REFERENCES Agenzia(Nome_Agenzia),
Tipo_host varchar(30) NOT NULL,
CONSTRAINT chk_tipo_host CHECK (Tipo_host IN ('Privato', 'Professionista')),

CONSTRAINT chk_host_attributi CHECK (
    (Tipo_host = 'Privato' AND Badge_Virtuali IS NOT NULL AND Nome_Agenzia IS NULL)
    OR
    (Tipo_host = 'Professionista' AND Badge_Virtuali IS NULL AND Nome_Agenzia IS NOT NULL))
);

CREATE TABLE Recapiti_Utente(

Email varchar(50) NOT NULL,
Numero_Utente BIGINT NOT NULL,
Nome_Contatto varchar(30) NOT NULL,
PRIMARY KEY (Email, Nome_Contatto),
FOREIGN KEY (Email) REFERENCES Utente(Email) 
);

CREATE TABLE Recapiti_Agenzia(

Nome_Agenzia varchar(40) NOT NULL,
Numero_Agenzia int(10) NOT NULL,
Nome_Recapito varchar(30) NOT NULL,
PRIMARY KEY (Nome_Agenzia, Nome_Recapito),
FOREIGN KEY (Nome_Agenzia) REFERENCES Agenzia(Nome_Agenzia)
);

CREATE TABLE Conoscenza(

Email varchar(50) NOT NULL,
Tipo_Lingua varchar(40) NOT NULL,
PRIMARY KEY (Email, Tipo_lingua),
FOREIGN KEY (Email) REFERENCES Host(Email),
FOREIGN KEY (Tipo_Lingua) REFERENCES Lingua(Tipo_Lingua)
);

CREATE TABLE Ottenimento(

Data_Ottenimento date NOT NULL,
Categoria varchar(40) NOT NULL,
Email varchar(50) NOT NULL,
CONSTRAINT fk_Email FOREIGN KEY (Email) REFERENCES Host(Email),
CONSTRAINT fk_Data_Ottenimento FOREIGN KEY (Categoria) REFERENCES Badge(Categoria)
);

CREATE TABLE Esperienza(

ID_Esperienza varchar(10) PRIMARY KEY,
Nome varchar(50) NOT NULL,
Prezzo_Unitario decimal(5,2) NOT NULL,
Data_esperienza date NOT NULL,
Descrizione varchar(300) NOT NULL,
Max_Partecipanti int(2) NOT NULL,
Tipo_Esperienza varchar(30) NOT NULL,
CONSTRAINT chk_tipo_esperienza CHECK (Tipo_Esperienza IN ('Corsi', 'Tour Guidati', 'Escursioni')),
Nome_Agenzia varchar(40) NOT NULL,
CONSTRAINT fk_Esperienza_Nome_agenzia FOREIGN KEY (Nome_agenzia) REFERENCES Agenzia(Nome_Agenzia),
Email varchar(50) NOT NULL,
CONSTRAINT fk_Esperienza_Email FOREIGN KEY (Email) REFERENCES Utente(Email)
);

CREATE TABLE Alloggio (

ID_Alloggio int(3) PRIMARY KEY,
Metri_Quadri decimal(5,2) NOT NULL,
Nome varchar(50) NOT NULL,
Via varchar(100) NOT NULL,
Numero_civico varchar(4) NOT NULL,
Tipo_Alloggio varchar(20) NOT NULL,
CONSTRAINT chk_tipo_alloggio CHECK (Tipo_alloggio IN ('Appartamento', 'Villa', 'Camera Singola')),
Max_Ospiti int(2) NOT NULL,
CONSTRAINT chk_Max_ospiti CHECK (Max_Ospiti>0 AND Max_Ospiti<10),
Costo DECIMAL (7,2) NOT NULL,
Descrizione varchar(200) NOT NULL,
Foto varchar(255) NOT NULL,
Utenze tinyint NULL,
CONSTRAINT chk_utenze CHECK (Utenze BETWEEN 0 AND 1 OR Utenze IS NULL),
Animali tinyint NULL,
CONSTRAINT chk_animali CHECK (Animali BETWEEN 0 AND 1 OR Animali IS NULL),
Bagno_Privato tinyint NULL,
CONSTRAINT chk_bagno_privato CHECK (Bagno_Privato BETWEEN 0 AND 1 OR Bagno_Privato IS NULL),
Genere_Specifico varchar(10) NULL,
CONSTRAINT chk_Genere_specifico CHECK (Genere_Specifico IN ('Uomo', 'Donna', 'Misto')),
Locali tinyint NULL,
CONSTRAINT chk_Locali CHECK (Locali > 0 OR Locali IS NULL),
Piani tinyint NULL,
CONSTRAINT chk_Piani CHECK (Piani > 0 OR Piani IS NULL),
Giardino tinyint NULL,
CONSTRAINT chk_Giardino CHECK (Giardino BETWEEN 0 AND 1 OR Giardino IS NULL),
ID_Città int(5) NOT NULL,
CONSTRAINT fk_ID_Città FOREIGN KEY (ID_Città) REFERENCES Città(ID_Città),
Email_Host VARCHAR(50) NOT NULL,
CONSTRAINT fk_alloggio_host
FOREIGN KEY (Email_Host) REFERENCES Host(Email),

CONSTRAINT chk_alloggio_attributi CHECK (
        -- APPARTAMENTO
        (Tipo_Alloggio = 'Appartamento' AND 
         Utenze IS NOT NULL AND Animali IS NOT NULL AND 
         Bagno_Privato IS NOT NULL AND Locali IS NOT NULL AND 
         Piani IS NOT NULL AND Giardino IS NULL AND Genere_Specifico IS NULL)
        OR
        -- VILLA
        (Tipo_Alloggio = 'Villa' AND 
         Utenze IS NOT NULL AND Animali IS NOT NULL AND 
         Bagno_Privato IS NOT NULL AND Locali IS NOT NULL AND 
         Piani IS NOT NULL AND Giardino IS NOT NULL AND Genere_Specifico IS NULL)
        OR
        -- CAMERA SINGOLA
        (Tipo_Alloggio = 'Camera Singola' AND
         Utenze IS NULL AND Animali IS NULL AND
         Bagno_Privato IS NOT NULL AND Locali IS NULL AND 
		Piani IS NULL AND Giardino IS NULL AND Genere_Specifico IS NOT NULL))
);

CREATE TABLE Prenotazione(

ID_Prenotazione varchar(10) PRIMARY KEY,
Data_Inizio date NOT NULL,
Data_Fine date NOT NULL,
CONSTRAINT chk_data CHECK (Data_Inizio < Data_Fine),
Ospiti int(2) NOT NULL,
Sconto decimal(5,2) NOT NULL,
CHECK (Sconto >=0),
Costo_Totale decimal(9,2) NOT NULL,
CHECK (Costo_Totale >= 0),
ID_Alloggio int(3) NOT NULL,
Email varchar(50) NOT NULL,
CONSTRAINT fk_ID_Alloggio FOREIGN KEY (ID_Alloggio) REFERENCES Alloggio(ID_Alloggio),
CONSTRAINT fk_Utente_Email FOREIGN KEY (Email) REFERENCES Utente(Email)
);

CREATE TABLE Recensione(

Descrizione varchar(500) NOT NULL, 
Data_rilascio date NOT NULL,
Qualità_complessiva tinyint NOT NULL,
CONSTRAINT chk_Qualità_complessiva CHECK (Qualità_complessiva BETWEEN 1 AND 5),
Pulizia tinyint NOT NULL,
CONSTRAINT chk_Pulizia CHECK (Pulizia BETWEEN 1 AND 5),
Precisione_Annuncio tinyint NOT NULL,
CONSTRAINT chk_Precisione_annuncio CHECK (Precisione_Annuncio BETWEEN 1 AND 5),
Disponibilità_Host tinyint NOT NULL,
CONSTRAINT chk_Disponibilità_Host CHECK  (Disponibilità_Host BETWEEN 1 AND 5),
ID_Prenotazione varchar(10) PRIMARY KEY,
CONSTRAINT fk_ID_Prenotazione FOREIGN KEY (ID_Prenotazione) REFERENCES Prenotazione(ID_Prenotazione) ON UPDATE CASCADE
);


CREATE TABLE Acquisto(

Data_Acquisto date NOT NULL,
Email varchar(50) NOT NULL,
ID_Esperienza varchar(20) NOT NULL,
PRIMARY KEY (Email, ID_Esperienza),
FOREIGN KEY (Email) REFERENCES Utente(Email),
FOREIGN KEY (ID_Esperienza) REFERENCES Esperienza(ID_Esperienza)
);

CREATE TABLE Punti_di_interesse(

Nome varchar(40) NOT NULL,
Tipo varchar(50) NOT NULL,
ID_Città int(5) NOT NULL,
PRIMARY KEY (Nome, ID_Città),
CONSTRAINT fk_Città_ID FOREIGN KEY (ID_Città) REFERENCES Città(ID_Città)
);

CREATE TABLE Fornitura(

ID_Alloggio int(3) NOT NULL,
Nome_servizio varchar(40) NOT NULL,
CONSTRAINT fk_Alloggio_ID FOREIGN KEY (ID_Alloggio) REFERENCES Alloggio(ID_Alloggio),
CONSTRAINT fk_Nome_servizio FOREIGN KEY (Nome_servizio) REFERENCES Servizio(Nome_servizio)
);
