package Database;


import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.sql.*;

public class OperationsDatabase {
    //OP1
    public static void prenotazioneAlloggio(String dataInizio, String dataFine, int ospiti, int idAlloggio, String email, double sconto) {

        //CONTROLLI DEGLI INPUT
        if (dataInizio == null || dataInizio.trim().isEmpty() || dataFine == null || dataFine.trim().isEmpty()) {
            System.out.println("Data Inizio/Fine non possono essere vuote!");
            return;
        }

        if (!dataInizio.matches("\\d{4}-\\d{2}-\\d{2}") || !dataFine.matches("\\d{4}-\\d{2}-\\d{2}")) {
            System.out.println("Data Inizio/Fine non valide! Formato: YYYY-MM-DD");
            return;
        }

        if (dataInizio.compareTo(dataFine) >= 0) {
            System.out.println("Data Inizio precedente a Data Fine!");
            return;
        }

        if (ospiti < 1 || ospiti > 10) {
            System.out.println("Numero di ospiti non deve essere minore di 1 o maggiore di 10!");
            return;
        }

        if (sconto < 0 || sconto > 100) {
            System.out.println("Sconto non deve essere minore di 0 o maggiore di 100!");
            return;
        }

        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email non deve essere vuota!");
            return;
        }


        try {
            //VERIFICA EMAIL UTENTE
            String verificaEmail = "SELECT Email FROM Utente WHERE Email = ?";
            try (PreparedStatement verificaEm = DatabaseConnection.getConnection().prepareStatement(verificaEmail)) {
                verificaEm.setString(1, email);
                ResultSet rsEmail = verificaEm.executeQuery();
                if (!rsEmail.next()) {
                    System.out.println("Email utente non trovata");
                    return;
                }
            }

            //VERIFICA DISPONIBILITA ALLOGGIO
            String queryVerificaDisponibilita = "SELECT COUNT(*) as ConflittiPrenotazioni " +
                    "FROM Prenotazione " +
                    "WHERE ID_Alloggio = ? " +
                    "AND NOT (Data_Fine <= ? OR Data_Inizio >= ?)";

            try (PreparedStatement verificaDisponibilita = DatabaseConnection.getConnection().prepareStatement(queryVerificaDisponibilita)) {
                verificaDisponibilita.setInt(1, idAlloggio);
                verificaDisponibilita.setString(2, dataInizio);
                verificaDisponibilita.setString(3, dataFine);

                ResultSet rsConflitti = verificaDisponibilita.executeQuery();
                if (rsConflitti.next()) {
                    int conflitti = rsConflitti.getInt("ConflittiPrenotazioni");
                    if (conflitti > 0) {
                        System.out.println("ERRORE: Alloggio NON disponibile nel periodo " + dataInizio + " - " + dataFine);
                        System.out.println("Ci sono " + conflitti + " prenotazione/i almeno, in quel periodo!");
                        return;
                    }
                }
            }

            System.out.println("Alloggio disponibile! Continuo con la prenotazione...\n");

            //GENERATORE DI UNA STRINGA CASUALE PER ID_prenotazione DI 7 LETTERE, TUTTE MAIUSCOLE
            String idPrenotazione = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

            //CALCOLO DELLO SCONTO E DEL COSTO TOTALE DELLA PRENOTAZIONE
            String alloggioQuery = "SELECT Costo FROM Alloggio WHERE ID_Alloggio = ?";
            double costoGiornaliero;

            try (PreparedStatement alloggioPS = DatabaseConnection.getConnection().prepareStatement(alloggioQuery)) {
                alloggioPS.setInt(1, idAlloggio);
                ResultSet rsAlloggio = alloggioPS.executeQuery();

                if (!rsAlloggio.next()) {
                    System.out.println("Errore, ID " + idAlloggio + " non trovato");
                    return;
                }

                costoGiornaliero = rsAlloggio.getDouble("Costo");
            }

            //CALCOLO DEL NUMERO DI GIORNI PER CALCOLO DEL COSTO TOTALE
            long giorni = ChronoUnit.DAYS.between(LocalDate.parse(dataInizio), LocalDate.parse(dataFine));

            //CALCOLO DELLO SCONTO (Sconto E` IN PERCENTUALE)
            double scontoint = (costoGiornaliero * giorni) * sconto / 100;

            //CALCOLO DEL COSTO FINALE
            double costoTotale = (costoGiornaliero * giorni) - scontoint;

            //INSERT PRENOTAZIONE
            String queryInsert = "INSERT INTO Prenotazione (ID_Prenotazione, Data_Inizio, Data_Fine, Ospiti, Sconto, Costo_Totale, ID_Alloggio, Email) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement insertPS = DatabaseConnection.getConnection().prepareStatement(queryInsert)) {
                insertPS.setString(1, idPrenotazione);
                insertPS.setString(2, dataInizio);
                insertPS.setString(3, dataFine);
                insertPS.setInt(4, ospiti);
                insertPS.setDouble(5, sconto);
                insertPS.setDouble(6, costoTotale);
                insertPS.setInt(7, idAlloggio);
                insertPS.setString(8, email);

                insertPS.executeUpdate();
            }
            //STAMPE DEI DATI
            System.out.println(" Prenotazione registrata con successo! ");
            System.out.println("  ID Prenotazione: " + idPrenotazione);
            System.out.println("  Email: " + email);
            System.out.println("  Data: " + dataInizio + " Al " + dataFine);
            System.out.println("  Ospiti: " + ospiti);
            System.out.println("  Giorni: " + (int) giorni);
            System.out.println("  Costo per notte: €" + String.format("%.2f", costoGiornaliero));
            System.out.println("  Sconto applicato: €" + String.format("%.2f", scontoint));
            System.out.println("  Costo totale: €" + String.format("%.2f", costoTotale));

        } catch (SQLException e) {
            System.out.println("Errore queryInsert OP1: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP2
    public static void acquistaEsperienza(String email, String idEsperienza) {

        //CONTROLLI DEGLI INPUT
        if (email == null || email.trim().isEmpty()) {
            System.out.println("Email non deve essere vuota!");
            return;
        }

        if (idEsperienza == null || idEsperienza.trim().isEmpty()) {
            System.out.println("ID Esperienza non deve essere vuota!");
            return;
        }

        try {
            //VERIFICA EMAIL UTENTE
            String verificaEmail = "SELECT Email FROM Utente WHERE Email = ?";
            try (PreparedStatement verificaEm = DatabaseConnection.getConnection().prepareStatement(verificaEmail)) {
                verificaEm.setString(1, email);
                ResultSet rsEmail = verificaEm.executeQuery();
                if (!rsEmail.next()) {
                    System.out.println("Email utente non trovata");
                    return;
                }
            }

            //VERIFICA ESPERIENZA
            String verificaEsperienza = "SELECT Nome, Prezzo_Unitario FROM Esperienza WHERE ID_Esperienza = ?";
            String nomeEsperienza;
            double prezzoEsperienza;

            try (PreparedStatement verificaEsperienzaPS = DatabaseConnection.getConnection().prepareStatement(verificaEsperienza)) {
                verificaEsperienzaPS.setString(1, idEsperienza);
                ResultSet rsEsperienza = verificaEsperienzaPS.executeQuery();
                if (!rsEsperienza.next()) {
                    System.out.println("Esperienza non trovata: " + idEsperienza);
                    return;
                }
                nomeEsperienza = rsEsperienza.getString("Nome"); //OTTENIAMO NOME ESPERIENZA
                prezzoEsperienza = rsEsperienza.getDouble("Prezzo_Unitario"); //OTTENIAMO PREZZO
            }
            LocalDate dataAcquisto = LocalDate.now(); //OTTENIAMO LA DATA

            //INSERT ACQUISTO ESPERIENZA
            String queryInsert = "INSERT INTO Acquisto (Data_Acquisto, Email, ID_Esperienza) VALUES (?, ?, ?)";
            try (PreparedStatement insertPS = DatabaseConnection.getConnection().prepareStatement(queryInsert)) {
                insertPS.setString(1, dataAcquisto.toString());
                insertPS.setString(2, email);
                insertPS.setString(3, idEsperienza);
                insertPS.executeUpdate();
            }
            System.out.println(" ESPERIENZA PRENOTATA CON SUCCESSO! ");
            System.out.println("Email: " + email);
            System.out.println("Esperienza: " + nomeEsperienza + " (ID: " + idEsperienza + ")");
            System.out.println("Data acquisto: " + dataAcquisto);
            System.out.println("Prezzo: €" + String.format("%.2f", prezzoEsperienza));
        } catch (SQLException e) {
            System.out.println("Errore OP2: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP3
    public static void aggiungiAlloggio(String nome, String via, String numeroCivico, String tipoAlloggio,
                                        double metriQuadri, int maxOspiti, double costo, String descrizione, String foto,
                                        Integer utenze, Integer animali, Integer bagnoPrivato, String genereSpecifico,
                                        Integer locali, Integer piani, Integer giardino, int idCitta, String emailHost) {
        try{
            //CONTROLLI DEGLI INPUT
            if(nome == null || nome.trim().isEmpty()){
                System.out.println("Nome Alloggio non deve essere vuoto!");
                return;
            }

            if(via == null || via.trim().isEmpty()){
                System.out.println("Via non deve essere vuota!");
                return;
            }

            if(numeroCivico == null || numeroCivico.trim().isEmpty()){
                System.out.println("Numero Civico non deve essere vuoto!");
                return;
            }

            if (!tipoAlloggio.matches("Appartamento|Villa|Camera Singola") || tipoAlloggio == null || tipoAlloggio.trim().isEmpty()){
                System.out.println("Tipo Alloggio non valido! Deve essere: Appartamento, Villa o Camera Singola");
                return;
            }

            if(metriQuadri <= 0){
                System.out.println("Metratura deve essere maggiore di 0!");
                return;
            }

            if(maxOspiti < 1 || maxOspiti >10){
                System.out.println("Ospiti deve essere maggiore di 1 e minore di 10!");
                return;
            }

            if(costo <= 0){
                System.out.println("Costo deve essere maggiore di 0!");
                return;
            }

            if(descrizione == null || descrizione.trim().isEmpty()){
                System.out.println("Descrizione non deve essere vuota!");
                return;
            }

            if(foto == null || foto.trim().isEmpty()){
                System.out.println("Link per le foto non deve essere vuoto!");
                return;
            }

            if(genereSpecifico != null && !genereSpecifico.matches("Uomo|Donna|Misto|0")){
                System.out.println("Genere Specifico non valido! Deve essere: Uomo, Donna o Misto oppure 0 se non è specificato!");
                return;
            }

            if (utenze != null && (utenze < 0 || utenze > 1)) {
                System.out.println("Utenze deve essere 0 o 1!");
                return;
            }

            if (animali != null && (animali < 0 || animali > 1)) {
                System.out.println("Animali deve essere 0 o 1!");
                return;
            }

            if (bagnoPrivato != null && (bagnoPrivato < 0 || bagnoPrivato > 1)) {
                System.out.println("Bagno privato deve essere 0 o 1!");
                return;
            }

            if (locali != null && locali < 0) {
                System.out.println("Locali non può essere negativo!");
                return;
            }

            if (piani != null && piani < 0) {
                System.out.println("Piani non può essere negativo!");
                return;
            }

            if (giardino != null && (giardino < 0 || giardino > 1)) {
                System.out.println("Giardino deve essere 0 o 1!");
                return;
            }

            if (emailHost == null || emailHost.trim().isEmpty()) {
                System.out.println("Email host non può essere vuota!");
                return;
            }

            //VERIFICA EMAIL HOST
            String verificaHost= "SELECT Email FROM Host WHERE Email = ?";
            try(PreparedStatement verificaHostPS = DatabaseConnection.getConnection().prepareStatement(verificaHost)){
                verificaHostPS.setString(1, emailHost);
                ResultSet rsHost = verificaHostPS.executeQuery();
                if(!rsHost.next()){
                    System.out.println("Host non trovato nel database. Email: " + emailHost);
                    return;
                }
            }

            //VERIFICA IDCITTA
            String verificaIDCitta = "SELECT ID_Città FROM Città WHERE ID_Città = ?";
            try(PreparedStatement verificaIDCittaPS = DatabaseConnection.getConnection().prepareStatement(verificaIDCitta)){
                verificaIDCittaPS.setInt(1, idCitta);
                ResultSet rsCitta = verificaIDCittaPS.executeQuery();
                if(!rsCitta.next()){
                    System.out.println("Citta` non trovata nel database. IDCitta`: " + idCitta);
                    return;
                }
            }

            String MaxIdQuery = "SELECT COALESCE(MAX(ID_Alloggio), 0) + 1 as nextId FROM Alloggio";
            try(PreparedStatement MaxIdPS = DatabaseConnection.getConnection().prepareStatement(MaxIdQuery)) {
                ResultSet rs = MaxIdPS.executeQuery();
                rs.next();
                int nextId = rs.getInt("nextId");

                //INSERT DEL NUOVO ALLOGGIO
                String queryInsert = "INSERT INTO Alloggio (ID_Alloggio, Nome, Via, Numero_civico, Tipo_Alloggio, Metri_Quadri, Max_Ospiti, Costo, Descrizione, Foto, Utenze, Animali, Bagno_Privato, Genere_Specifico, Locali, Piani, Giardino, ID_Città, Email_Host)" +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement insertPS = DatabaseConnection.getConnection().prepareStatement(queryInsert)) {
                    insertPS.setInt(1, nextId);
                    insertPS.setString(2, nome);
                    insertPS.setString(3, via);
                    insertPS.setString(4, numeroCivico);
                    insertPS.setString(5, tipoAlloggio);
                    insertPS.setDouble(6, metriQuadri);
                    insertPS.setInt(7, maxOspiti);
                    insertPS.setDouble(8, costo);
                    insertPS.setString(9, descrizione);
                    insertPS.setString(10, foto);

                    if (tipoAlloggio.equals("Appartamento")) {

                        insertPS.setInt(11, utenze != null ? utenze : 0);
                        insertPS.setInt(12, animali != null ? animali : 0);
                        insertPS.setInt(13, bagnoPrivato != null ? bagnoPrivato : 0);
                        insertPS.setNull(14, Types.VARCHAR);
                        insertPS.setInt(15, locali != null ? locali : 0);
                        insertPS.setInt(16, piani != null ? piani : 0);
                        insertPS.setNull(17, Types.INTEGER);

                    } else if (tipoAlloggio.equals("Villa")) {

                        insertPS.setInt(11, utenze != null ? utenze : 0);
                        insertPS.setInt(12, animali != null ? animali : 0);
                        insertPS.setInt(13, bagnoPrivato != null ? bagnoPrivato : 0);
                        insertPS.setNull(14, Types.VARCHAR);
                        insertPS.setInt(15, locali != null ? locali : 0);
                        insertPS.setInt(16, piani != null ? piani : 0);
                        insertPS.setInt(17, giardino != null ? giardino : 0);

                    } else if (tipoAlloggio.equals("Camera Singola")) {

                        insertPS.setNull(11, Types.INTEGER);
                        insertPS.setNull(12, Types.INTEGER);
                        insertPS.setInt(13, bagnoPrivato != null ? bagnoPrivato : 0);
                        insertPS.setString(14, genereSpecifico != null ? genereSpecifico : "Misto");
                        insertPS.setNull(15, Types.INTEGER);
                        insertPS.setNull(16, Types.INTEGER);
                        insertPS.setNull(17, Types.INTEGER);
                    }

                    insertPS.setInt(18, idCitta);
                    insertPS.setString(19, emailHost);

                    insertPS.executeUpdate();
                }

                System.out.println(" ALLOGGIO AGGIUNTO CON SUCCESSO! ");
                System.out.println(" RIEPILOGO ALLOGGIO: ");
                System.out.println("Nome: " + nome);
                System.out.println("Tipo: " + tipoAlloggio);
                System.out.println("Indirizzo: " + via + ", " + numeroCivico);
                System.out.println("Metratura: " + metriQuadri + " m²");
                System.out.println("Max ospiti: " + maxOspiti);
                System.out.println("Costo per notte: €" + String.format("%.2f", costo));
                System.out.println("Descrizione: " + descrizione);
            }
        } catch (SQLException e) {
            System.out.println("Errore nell'aggiunta dell'alloggio: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP4
    public static void aggiungiServizio(int idAlloggio, String nomeServizio){

        //CONTROLLI DEGLI INPUT
        if(idAlloggio <= 0){
            System.out.println("ID Alloggio non deve essere minore o uguale di 0!");
            return;
        }

        if(nomeServizio == null || nomeServizio.trim().isEmpty()){
            System.out.println("Nome Servizio non deve essere vuoto!");
            return;
        }

        try{
            //VERIFICA ID ALLOGGIO
            String verificaAlloggio = "SELECT ID_Alloggio FROM Alloggio WHERE ID_Alloggio = ?";
            try(PreparedStatement verificaAlloggioPS = DatabaseConnection.getConnection().prepareStatement(verificaAlloggio)){
                verificaAlloggioPS.setInt(1, idAlloggio);
                ResultSet rsAlloggio = verificaAlloggioPS.executeQuery();
                if(!rsAlloggio.next()){
                    System.out.println("ID Alloggio non trovato nel database. ID: " + idAlloggio);
                    return;
                }
            }

            //VERIFICA SERVIZIO
            String verificaServizio = "SELECT Nome_servizio FROM Servizio WHERE Nome_Servizio = ?";
            try(PreparedStatement verificaServizioPS = DatabaseConnection.getConnection().prepareStatement(verificaServizio)){
                verificaServizioPS.setString(1, nomeServizio);
                ResultSet rsServizio = verificaServizioPS.executeQuery();
                if(!rsServizio.next()){
                    System.out.println("Servizio non trovato nel database. Servizio: " + nomeServizio);
                    return;
                }
            }

            //VERIFICA TRA SERVIZIO - ALLOGGIO
            String verificaDuplicato = "SELECT Nome_servizio FROM Fornitura WHERE ID_Alloggio = ? AND Nome_Servizio = ?";
            try(PreparedStatement verificaDuplicatoPS = DatabaseConnection.getConnection().prepareStatement(verificaDuplicato)){
                verificaDuplicatoPS.setInt(1, idAlloggio);
                verificaDuplicatoPS.setString(2, nomeServizio);
                ResultSet rsDuplicato = verificaDuplicatoPS.executeQuery();
                if(rsDuplicato.next()){
                    System.out.println("Servizio gia` assegnato all'alloggio!");
                    return;
                }
            }

            //INSERT SERVIZIO - ALLOGGIO
            String queryInsert = "INSERT INTO Fornitura (ID_Alloggio, Nome_Servizio) VALUES (?, ?)";
            try(PreparedStatement insertPS = DatabaseConnection.getConnection().prepareStatement(queryInsert)){
                insertPS.setInt(1, idAlloggio);
                insertPS.setString(2, nomeServizio);
                insertPS.executeUpdate();
            }
            System.out.println(" Servizio aggiunto con successo! ");
            System.out.println("ID Alloggio: " + idAlloggio);
            System.out.println("Servizio: " + nomeServizio);

        }catch(SQLException e){
            System.out.println("Errore aggiunta servizio: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP5
    public static void modificaLocali(int idAlloggio, int nLocali) {

        // CONTROLLI DEGLI INPUT
        if (idAlloggio <= 0) {
            System.out.println("ID Alloggio non valido!");
            return;
        }

        if (nLocali <= 0) {
            System.out.println("Numero Locali deve essere maggiore di 0!");
            return;
        }

        try {

            String verificaAlloggio = "SELECT ID_Alloggio, Tipo_Alloggio, Locali, Nome FROM Alloggio WHERE ID_Alloggio = ?";
            String tipoAlloggio;
            int locali;
            String nomeAlloggio;

            //VERIFICA ID ALLOGGIO
            try (PreparedStatement verificaAlloggioPS = DatabaseConnection.getConnection().prepareStatement(verificaAlloggio)) {
                verificaAlloggioPS.setInt(1, idAlloggio);
                ResultSet rsAlloggio = verificaAlloggioPS.executeQuery();
                if (!rsAlloggio.next()) {
                    System.out.println("Alloggio non trovato nel database. ID: " + idAlloggio);
                    return;
                }
                tipoAlloggio = rsAlloggio.getString("Tipo_Alloggio");
                locali = rsAlloggio.getInt("Locali");
                nomeAlloggio = rsAlloggio.getString("Nome");
            }

            // VERIFICA TIPO ALLOGGIO
            if (!tipoAlloggio.equals("Appartamento")) {
                System.out.println("Errore! Solo gli Appartamenti hanno la proprietà 'Locali'!");
                System.out.println("Tipo alloggio: " + tipoAlloggio);
                return;
            }

            // UPDATE LOCALI
            String queryUpdate = "UPDATE Alloggio SET Locali = ? WHERE ID_Alloggio = ?";
            try (PreparedStatement updatePS = DatabaseConnection.getConnection().prepareStatement(queryUpdate)) {
                updatePS.setInt(1, nLocali);
                updatePS.setInt(2, idAlloggio);
                updatePS.executeUpdate();
            }

            System.out.println(" LOCALI MODIFICATI CON SUCCESSO! ");
            System.out.println("ID Alloggio: " + idAlloggio);
            System.out.println("Nome: " + nomeAlloggio);
            System.out.println("Tipo: " + tipoAlloggio);
            System.out.println("Locali precedenti: " + locali);
            System.out.println("Nuovi locali: " + nLocali);

        } catch (SQLException e) {
            System.out.println("Errore nell'update del numero di locali: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP6
    public static void stampaPrenotazioni () {

        String prenotazioniTot = "SELECT * FROM Prenotazione";
        int prenotazioniTotali = 1;

        try(PreparedStatement stampaPrenotazioniPS = DatabaseConnection.getConnection().prepareStatement(prenotazioniTot)){
            //ESECUZIONE QUERY
            ResultSet rsPrenotazioni = stampaPrenotazioniPS.executeQuery();
            System.out.println("REGISTRO PRENOTAZIONI:");

            while (rsPrenotazioni.next()){

                //STAMPA DELLE PRENOTAZIONI
                String idPrenotazione = rsPrenotazioni.getString("ID_Prenotazione");
                String dataInizio = rsPrenotazioni.getString("Data_Inizio");
                String dataFine = rsPrenotazioni.getString("Data_Fine");
                int ospiti = rsPrenotazioni.getInt("Ospiti");
                double sconto = rsPrenotazioni.getDouble("Sconto");
                double costoTotale = rsPrenotazioni.getDouble("Costo_Totale");
                int idAlloggio = rsPrenotazioni.getInt("ID_Alloggio");
                String email = rsPrenotazioni.getString("Email");

                System.out.println("PRENOTAZIONE " + prenotazioniTotali);
                System.out.println("ID Prenotazione: " + idPrenotazione);
                System.out.println("Periodo di soggiorno: " + dataInizio + " Al " + dataFine);
                System.out.println("Ospiti presenti: " + ospiti);
                System.out.println("Sconto applicato: " + sconto + "%");
                System.out.println("Costo finale del soggiorno: " + costoTotale + "€");
                System.out.println("ID dell'alloggio scelto: " + idAlloggio);
                System.out.println("Email dell'utente: " + email);
                System.out.println();
                prenotazioniTotali++;
            }

        }
        catch(SQLException e){
            System.out.println("Errore OP6: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e){
            System.out.println("Errore: " + e.getMessage());
        }

    }

    //OP7
    public static void stampaProfessionistiAgenzia (String nomeAgenzia){

        //CONTROLLI DEGLI INPUT
        if(nomeAgenzia == null || nomeAgenzia.trim().isEmpty()){
            System.out.println("Nome Agenzia non deve essere vuoto!");
            return;
        }

        //CONTROLLO AGENZIA
        String queryVerificaAgenzia = "SELECT Nome_Agenzia FROM Agenzia WHERE Nome_Agenzia = ?";
        try(PreparedStatement verificaAgenziaPS = DatabaseConnection.getConnection().prepareStatement(queryVerificaAgenzia)) {
            verificaAgenziaPS.setString(1, nomeAgenzia);
            ResultSet rsAgenzia = verificaAgenziaPS.executeQuery();
            if (!rsAgenzia.next()) {
                System.out.println("Agenzia non trovata nel database! Nome: " + nomeAgenzia);
                return;
            }
        } catch (SQLException e){
            System.out.println("Errore nella verifica dell'agenzia: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        //QUERY STAMPA PROFESSIONISTI
        String query = "SELECT * FROM Host WHERE Tipo_Host = 'Professionista' AND Nome_Agenzia = ? ";
        try(PreparedStatement stampaProfessionsitiPS = DatabaseConnection.getConnection().prepareStatement(query)){
            stampaProfessionsitiPS.setString(1, nomeAgenzia);
            ResultSet rsProfessionisti = stampaProfessionsitiPS.executeQuery();
            System.out.println("PROFESSIONISTI PER AGENZIA " + nomeAgenzia);

            while(rsProfessionisti.next()){

                String email = rsProfessionisti.getString("Email");
                double TassoRisposta = rsProfessionisti.getDouble("Tasso_Risposta");
                String Nazionalità = rsProfessionisti.getString("Nazionalità");

                System.out.println("Email: " + email);
                System.out.println("Nazionalità: " + Nazionalità);
                System.out.println("Tasso di risposta: " + TassoRisposta);
                System.out.println();

            }
        }
        catch(SQLException e){
            System.out.println("Errore OP7: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e){
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP8
    public static void stampaUtenti(){

        //QUERY STAMPA UTENTI E NUMERO PRENOTAZIONI
        String query = "SELECT Utente.Email, Utente.Nome, Utente.Cognome, Utente.Nazionalità, Utente.Bio, " +
                "COUNT(Prenotazione.ID_Prenotazione) as NumeroPrenotazioni " +
                "FROM Utente " +
                "LEFT JOIN Prenotazione ON Utente.Email = Prenotazione.Email " +
                "GROUP BY Utente.Email, Utente.Nome, Utente.Cognome, Utente.Nazionalità, Utente.Bio";
        try(PreparedStatement stampaUtentiPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsUtenti = stampaUtentiPS.executeQuery();
            System.out.println("REGISTRO UTENTI");

            while(rsUtenti.next()){

                //STAMPA UTENTI
                String email = rsUtenti.getString("Email");
                String nome = rsUtenti.getString("Nome");
                String cognome = rsUtenti.getString("Cognome");
                String nazionalità = rsUtenti.getString("Nazionalità");
                String bio = rsUtenti.getString("Bio");
                int numeroPrenotazioni = rsUtenti.getInt("NumeroPrenotazioni");

                System.out.println("Nome: " + nome);
                System.out.println("Cognome: " + cognome);
                System.out.println("Email: " + email);
                System.out.println("Nazionalità: " + nazionalità);
                if(bio != null && !bio.isEmpty()){
                    System.out.println("Biografia: " + bio);
                }else{
                    System.out.println("Biografia: Non specificata");
                }
                System.out.println("Prenotazioni effettuate: " + numeroPrenotazioni);
                System.out.println();
            }
        }
        catch(SQLException e){
            System.out.println("Errore OP8: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e){
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP9
    public static void stampaAlloggiHost(){

        //QUERY STAMPA ALLOGGI PER HOST
        String query = "SELECT Host.Email, Host.Nazionalità, Host.Tipo_host, " +
                "COUNT(Alloggio.ID_Alloggio) as NumeroAlloggi " +
                "FROM Host " +
                "LEFT JOIN Alloggio ON Host.Email = Alloggio.Email_Host " +
                "GROUP BY Host.Email, Host.Nazionalità, Host.Tipo_host";

        int numeroHost = 0;
        try(PreparedStatement stampaAlloggiPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsAlloggi = stampaAlloggiPS.executeQuery();

            System.out.println(" ALLOGGI GESTITI DA OGNI HOST ");

            while(rsAlloggi.next()){

                String email = rsAlloggi.getString("Email");
                String nazionalita = rsAlloggi.getString("Nazionalità");
                String tipoHost = rsAlloggi.getString("Tipo_host");
                int numeroAlloggi = rsAlloggi.getInt("NumeroAlloggi");

                System.out.println("Host " + (numeroHost + 1));
                System.out.println("Email: " + email);
                System.out.println("Nazionalità: " + nazionalita);
                System.out.println("Tipo Host: " + tipoHost);
                System.out.println("Numero Alloggi getsiti: " + numeroAlloggi);
                System.out.println();

                numeroHost++;
            }
        }catch (SQLException e){
            System.out.println("Errore OP9: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP10
    public static void ricercaAlloggiDisponibili(String dataInizio, String dataFine, int numeroOspiti){

        //CONTROLLI DEGLI INPUT
        if(dataInizio == null || dataInizio.trim().isEmpty()){
            System.out.println("Data Inizio non deve essere vuota!");
            return;
        }

        if(dataFine == null || dataFine.trim().isEmpty()){
            System.out.println("Data Fine non deve essere vuota!");
            return;
        }

        if(numeroOspiti <= 0){
            System.out.println("Numero ospiti deve essere maggiore di 0!");
            return;
        }

        try{
            LocalDate inizio = LocalDate.parse(dataInizio);
            LocalDate fine = LocalDate.parse(dataFine);

            if(inizio.isAfter(fine)){
                System.out.println("Data Inizio non puo` essere successiva a Data Fine!");
                return;
            }

            if(inizio.isBefore(LocalDate.now())){
                System.out.println("Data Inizio non puo` essere nel passato!");
                return;
            }
        }catch(DateTimeParseException e){
            System.out.println("Formato data non valido! Formato: YYYY-MM-DD");
            return;
        }

        //QUERY RICERCA
        String query = "SELECT Alloggio.ID_Alloggio, Alloggio.Nome, Alloggio.Via, Alloggio.Numero_civico, Alloggio.Tipo_Alloggio, " +
                "Alloggio.Max_Ospiti, Alloggio.Costo, Alloggio.Descrizione, Alloggio.Email_Host " +
                "FROM Alloggio " +
                "WHERE Alloggio.Max_Ospiti >= ? " +
                "AND Alloggio.ID_Alloggio NOT IN ( SELECT Prenotazione.ID_Alloggio FROM Prenotazione " +
                "WHERE(Prenotazione.Data_Inizio < ? AND Prenotazione.Data_Fine > ?))";
        try(PreparedStatement ricercaPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ricercaPS.setInt(1, numeroOspiti);
            ricercaPS.setString(2, dataFine);
            ricercaPS.setString(3, dataInizio);
            ResultSet rsAlloggi = ricercaPS.executeQuery();

            System.out.println(" RICERCA ALLOGGI DISPONIBILI ");
            System.out.println("Dal: " + dataInizio + "Al: " + dataFine);
            System.out.println("Ospiti: " + numeroOspiti);
            System.out.println();

            int numeroAlloggio = 0;
            while(rsAlloggi.next()){
                int idAlloggio = rsAlloggi.getInt("ID_Alloggio");
                String nome = rsAlloggi.getString("Nome");
                String via = rsAlloggi.getString("Via");
                String numeroCivico = rsAlloggi.getString("Numero_civico");
                String tipoAlloggio = rsAlloggi.getString("Tipo_Alloggio");
                int maxOspiti = rsAlloggi.getInt("Max_Ospiti");
                double costo = rsAlloggi.getDouble("Costo");
                String descrizione = rsAlloggi.getString("Descrizione");
                String emailHost = rsAlloggi.getString("Email_Host");

                System.out.println("Alloggio: " + (numeroAlloggio + 1));
                System.out.println("ID: " + idAlloggio);
                System.out.println("Nome: " + nome);
                System.out.println("Indirizzo: " + via + ", " + numeroCivico);
                System.out.println("Tipo: " + tipoAlloggio);
                System.out.println("Max ospiti: " + maxOspiti);
                System.out.println("Costo per notte: " +String.format("%.2f", costo));
                System.out.println("Descrizione: " + descrizione);
                System.out.println("Host: " + emailHost);
                System.out.println();
                numeroAlloggio++;
            }
        }catch (SQLException e){
            System.out.println("Errore OP10: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP11
    public static void stampaPrenotazioni30giorni(){
        //QUERY STAMPA PRENOTAZIONI DEGLI UTENTI >= 30
        String query = "SELECT Utente.Email, Utente.Nome, Utente.Cognome, Utente.Nazionalità " +
                "FROM Utente " +
                "LEFT JOIN Prenotazione ON Utente.email = Prenotazione.Email " +
                "GROUP BY Utente.Email, Utente.Nome, Utente.Cognome, Utente.Nazionalità " +
                "HAVING SUM(DATEDIFF(Prenotazione.Data_Fine, Prenotazione.Data_Inizio)) >= 30";
        try(PreparedStatement stampaPrenotazioniPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsPrenotazioni = stampaPrenotazioniPS.executeQuery();

            System.out.println(" UTENTI CON PRENOTAZIONI >= 30 GIORNI ");
            System.out.println();

            int numeroutente = 0;
            while(rsPrenotazioni.next()){
                String email = rsPrenotazioni.getString("Email");
                String nome = rsPrenotazioni.getString("Nome");
                String cognome = rsPrenotazioni.getString("Cognome");
                String nazionalita = rsPrenotazioni.getString("Nazionalità");

                System.out.println("UTENTE " + (numeroutente + 1));
                System.out.println("Email: " + email);
                System.out.println("Nome: " + nome + " " + cognome);
                System.out.println("Nazionalità: " + nazionalita);
                System.out.println();

                numeroutente++;
            }
        }catch(SQLException e){
            System.out.println("Errore OP11: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP12
    public static void stampaRatingHostMedio(){
        //QUERY RICERCA
        String query = "SELECT Host.Email, Host.Nazionalità, Host.Tipo_host, " +
                "AVG(Recensione.Disponibilità_Host) as RatingDisponibilità, " +
                "AVG(Recensione.Qualità_complessiva) as RatingQualità, " +
                "AVG(Recensione.Precisione_Annuncio) as RatingPrecisione, " +
                "AVG(Recensione.Pulizia) as RatingPulizia " +
                "FROM Host " +
                "LEFT JOIN Alloggio ON Host.Email = Alloggio.Email_Host " +
                "LEFT JOIN Prenotazione ON Alloggio.ID_Alloggio = Prenotazione.ID_Alloggio " +
                "LEFT JOIN Recensione ON Prenotazione.ID_Prenotazione = Recensione.ID_Prenotazione " +
                "WHERE Recensione.ID_Prenotazione IS NOT NULL " +
                "GROUP BY Host.Email, Host.Nazionalità, Host.Tipo_host";
        try(PreparedStatement stampaRatingPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsRating = stampaRatingPS.executeQuery();

            System.out.println(" RATING MEDIO DI OGNI HOST ");
            System.out.println();

            int numeroHost = 0;
            while(rsRating.next()){
                String email = rsRating.getString("Email");
                String nazionalita = rsRating.getString("Nazionalità");
                String tipoHost = rsRating.getString("Tipo_host");
                double ratingDisponibilita = rsRating.getDouble("RatingDisponibilità");
                double ratingQualita = rsRating.getDouble("RatingQualità");
                double ratingPrecisione = rsRating.getDouble("RatingPrecisione");
                double ratingPulizia = rsRating.getDouble("RatingPulizia");

                System.out.println(" HOST " + (numeroHost + 1));
                System.out.println("Email: " + email);
                System.out.println("Nazionalita`: " + nazionalita);
                System.out.println("Tipo Host: " + tipoHost);
                System.out.println(" MEDIA DEI RATING ");
                System.out.println("Rating Disponibilita` Host : " + String.format("%.2f", ratingDisponibilita));
                System.out.println("Rating Qualita` Complessiva: " + String.format("%.2f", ratingQualita));
                System.out.println("Rating Precisione Annuncio: " + String.format("%.2f", ratingPrecisione));
                System.out.println("Rating Pulizia : " + String.format("%.2f", ratingPulizia));
                System.out.println();

                numeroHost++;
            }
        }catch(SQLException e){
            System.out.println("Errore OP12: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP13
    public static void stampaClassificaHost(){
        //QUERY STAMPA CLASSIFICA
        String query = "SELECT Host.Email, Host.Nazionalità, Host.Tipo_host, " +
                "COUNT(Recensione.ID_Prenotazione) as NumeroRecensioni " +
                "FROM Host " +
                "LEFT JOIN Alloggio ON Host.Email = Alloggio.Email_Host " +
                "LEFT JOIN Prenotazione ON Alloggio.ID_Alloggio = Prenotazione.ID_Alloggio " +
                "LEFT JOIN Recensione ON Prenotazione.ID_Prenotazione = Recensione.ID_Prenotazione " +
                "GROUP BY Host.Email, Host.Nazionalità, Host.Tipo_host " +
                "ORDER BY NumeroRecensioni DESC";
        try(PreparedStatement stampaClassificaPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsClassifica = stampaClassificaPS.executeQuery();

            System.out.println(" CLASSIFICA HOST PER NUMERO DI RECENSIONI ");
            System.out.println();

            int posizione = 0;
            while(rsClassifica.next()){
                String email = rsClassifica.getString("Email");
                String nazionalita = rsClassifica.getString("Nazionalità");
                String tipoHost = rsClassifica.getString("Tipo_host");
                int numeroRecensioni = rsClassifica.getInt("NumeroRecensioni");

                System.out.println(" POSIZIONE: " + (posizione + 1));
                System.out.println("Email: " + email);
                System.out.println("Nazionalita`: " + nazionalita);
                System.out.println("Tipo Host: " + tipoHost);
                System.out.println("Numero Recensioni: " + numeroRecensioni);
                System.out.println();

                posizione++;
            }
        }catch (SQLException e){
            System.out.println("Errore OP13: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP14
    public static void stampaAlloggi30Ospiti(){
        //QUERY STAMPA ALLOGGI CON TOT.OSPITI > 30
        String query = "SELECT Alloggio.Nome, Alloggio.Descrizione, " +
                "SUM(Prenotazione.Ospiti) as OspitiTotali " +
                "FROM Alloggio " +
                "LEFT JOIN Prenotazione ON Alloggio.ID_Alloggio = Prenotazione.ID_Alloggio " +
                "GROUP BY Alloggio.Nome, Alloggio.Descrizione " +
                "HAVING SUM(Prenotazione.Ospiti) >= 30";

        try(PreparedStatement stampaAlloggiPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsAlloggi = stampaAlloggiPS.executeQuery();

            System.out.println(" ALLOGGI CHE HANNO OSPITATO >= 30 OSPITI ");
            System.out.println();

            int numeroAlloggio = 0;
            while(rsAlloggi.next()){
                String nome = rsAlloggi.getString("Nome");
                String descrizione = rsAlloggi.getString("Descrizione");
                int ospitiTotali = rsAlloggi.getInt("OspitiTotali");

                System.out.println("ALLOGGIO " + (numeroAlloggio + 1));
                System.out.println("Nome: " + nome);
                System.out.println("Descrizione: " + descrizione);
                System.out.println("Ospiti Totali ospitati: " + ospitiTotali);
                System.out.println();

                numeroAlloggio++;
            }
        }catch(SQLException e){
            System.out.println("Errore OP14: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    //OP15
    public static void stampaUtentisenzaEsperienza(){
        //QUERY STAMPA UTENTI SENZA ESPERIENZA
        String query = "SELECT Utente.Email, Utente.Nome, Utente.Cognome, Utente.Nazionalità " +
                "FROM Utente " +
                "LEFT JOIN Acquisto ON Utente.Email = Acquisto.Email " +
                "WHERE Acquisto.Email IS NULL " +
                "GROUP BY Utente.Email, Utente.Nome, Utente.Cognome, Utente.Nazionalità";

        try(PreparedStatement stampaUtentiPS = DatabaseConnection.getConnection().prepareStatement(query)){
            ResultSet rsUtenti = stampaUtentiPS.executeQuery();

            System.out.println(" UTENTI CHE NON HANNO PRENOTATO ESPERIENZE ");
            System.out.println();

            int numeroUtente = 0;
            while(rsUtenti.next()){

                String email = rsUtenti.getString("Email");
                String nome = rsUtenti.getString("Nome");
                String cognome = rsUtenti.getString("Cognome");
                String nazionalita = rsUtenti.getString("Nazionalità");

                System.out.println(" Utente " + (numeroUtente + 1));
                System.out.println("Email: " + email);
                System.out.println("Nome: " + nome);
                System.out.println("Cognome: " + cognome);
                System.out.println("Nazionalità: " + nazionalita);
                System.out.println();

                numeroUtente++;
            }
        }catch (SQLException e){
            System.out.println("Errore OP15: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }
}