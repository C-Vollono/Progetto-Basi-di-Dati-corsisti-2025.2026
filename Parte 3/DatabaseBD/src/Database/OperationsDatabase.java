package Database;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.sql.*;

public class OperationsDatabase {

    /*Operazione1: REGISTRAZIONE DI UNA NUOVA PRENOTAZIONE IN ALLOGGIO
        - L'utente inserisce come dati:
        - Le date di Inizio e Fine della Prenotazione (Formato "YYYY-MM-DD")
        - Numero di ospiti
        - Id identificativo dell'alloggio che si vuole prenotare
        - Email dell'utente che deve essere registrato
     */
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
            System.out.println("  Data: " + dataInizio + " - " + dataFine);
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

            if(genereSpecifico != null && !genereSpecifico.matches("Uomo|Donna|Misto")){
                System.out.println("Genere Specifico non valido! Deve essere: Uomo, Donna o Misto");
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

                    if (utenze != null) insertPS.setInt(11, utenze);
                    else insertPS.setNull(11, Types.TINYINT);

                    if (animali != null) insertPS.setInt(12, animali);
                    else insertPS.setNull(12, Types.TINYINT);

                    if (bagnoPrivato != null) insertPS.setInt(13, bagnoPrivato);
                    else insertPS.setNull(13, Types.TINYINT);

                    insertPS.setString(14, genereSpecifico);

                    if (locali != null) insertPS.setInt(15, locali);
                    else insertPS.setNull(15, Types.TINYINT);

                    if (piani != null) insertPS.setInt(16, piani);
                    else insertPS.setNull(16, Types.TINYINT);

                    if (giardino != null) insertPS.setInt(17, giardino);
                    else insertPS.setNull(17, Types.TINYINT);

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


}