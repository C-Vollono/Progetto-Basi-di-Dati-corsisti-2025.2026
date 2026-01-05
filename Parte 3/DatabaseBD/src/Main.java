import java.util.Scanner;
import Database.DatabaseConnection;
import Database.OperationsDatabase;
import java.sql.Types;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        boolean continua = true;
        
        // Connessione al database
        DatabaseConnection.getConnection();
        
        while (continua) {
            System.out.println("\n========== MENU PRINCIPALE ==========");
            System.out.println("1. Prenota un Alloggio (OP1)");
            System.out.println("2. Acquista un'Esperienza (OP2)");
            System.out.println("3. Aggiungi Alloggio (OP3)");
            System.out.println("4. Aggiungi Servizio (OP4)");
            System.out.println("5. Modifica Locali (OP5)");
            System.out.println("6. Stampa Prenotazioni (OP6)");
            System.out.println("7. Stampa Professionisti Agenzia (OP7)");
            System.out.println("8. Stampa Utenti (OP8)");
            System.out.println("9. Stampa Alloggi per Host (OP9)");
            System.out.println("10. Ricerca Alloggi Disponibili (OP10)");
            System.out.println("11. Stampa Prenotazioni >30 Giorni (OP11)");
            System.out.println("12. Stampa Rating Host Medio (OP12)");
            System.out.println("13. Stampa Classifica Host (OP13)");
            System.out.println("14. Stampa Alloggi >=30 Ospiti (OP14)");
            System.out.println("15. Stampa Utenti senza Esperienze (OP15)");
            System.out.println("16. Esci");
            System.out.print("Scegli un'opzione: ");
            
            int scelta = scanner.nextInt();
            scanner.nextLine(); // Consuma il newline
            
            switch (scelta) {
                case 1:
                    prenotaAlloggio(scanner);
                    break;
                case 2:
                    acquistaEsperienza(scanner);
                    break;
                case 3:
                    aggiungiAlloggio(scanner);
                    break;
                case 4:
                    aggiungiServizio(scanner);
                    break;
                case 5:
                    modificaLocali(scanner);
                    break;
                case 6:
                    OperationsDatabase.stampaPrenotazioni();
                    break;
                case 7:
                    stampaProfessionisti(scanner);
                    break;
                case 8:
                    OperationsDatabase.stampaUtenti();
                    break;
                case 9:
                    OperationsDatabase.stampaAlloggiHost();
                    break;
                case 10:
                    ricercaAlloggiDisponibili(scanner);
                    break;
                case 11:
                    OperationsDatabase.stampaPrenotazioni30giorni();
                    break;
                case 12:
                    OperationsDatabase.stampaRatingHostMedio();
                    break;
                case 13:
                    OperationsDatabase.stampaClassificaHost();
                    break;
                case 14:
                    OperationsDatabase.stampaAlloggi30Ospiti();
                    break;
                case 15:
                    OperationsDatabase.stampaUtentisenzaEsperienza();
                    break;
                case 16:
                    continua = false;
                    System.out.println("Disconnessione dal database...");
                    DatabaseConnection.closeConnection();
                    System.out.println("Arrivederci!");
                    break;
                default:
                    System.out.println("Opzione non valida!");
            }
        }
        
        scanner.close();
    }
    
    // OP1 - Prenotazione Alloggio
    private static void prenotaAlloggio(Scanner scanner) {
        System.out.println("\n--- PRENOTAZIONE ALLOGGIO (OP1) ---");
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("ID Alloggio: ");
        int idAlloggio = scanner.nextInt();
        
        System.out.print("Data Inizio (YYYY-MM-DD): ");
        String dataInizio = scanner.next();
        
        System.out.print("Data Fine (YYYY-MM-DD): ");
        String dataFine = scanner.next();
        
        System.out.print("Numero Ospiti: ");
        int ospiti = scanner.nextInt();
        
        System.out.print("Sconto (%): ");
        double sconto = scanner.nextDouble();
        
        scanner.nextLine();
        
        OperationsDatabase.prenotazioneAlloggio(dataInizio, dataFine, ospiti, idAlloggio, email, sconto);
    }
    
    // OP2 - Acquisto Esperienza
    private static void acquistaEsperienza(Scanner scanner) {
        System.out.println("\n--- ACQUISTO ESPERIENZA (OP2) ---");
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("ID Esperienza: ");
        String idEsperienza = scanner.nextLine();
        
        OperationsDatabase.acquistaEsperienza(email, idEsperienza);
    }
    
    // OP3 - Aggiungi Alloggio
    private static void aggiungiAlloggio(Scanner scanner) {
        System.out.println("\n--- AGGIUNGI ALLOGGIO (OP3) ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Via: ");
        String via = scanner.nextLine();

        System.out.print("Numero Civico: ");
        String numeroCivico = scanner.nextLine();

        System.out.print("Tipo Alloggio (Appartamento/Villa/Camera Singola): ");
        String tipoAlloggio = scanner.nextLine();

        System.out.print("Metri Quadri: ");
        double metriQuadri = scanner.nextDouble();

        System.out.print("Max Ospiti: ");
        int maxOspiti = scanner.nextInt();

        System.out.print("Costo per notte: ");
        double costo = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Descrizione: ");
        String descrizione = scanner.nextLine();

        System.out.print("Link Foto: ");
        String foto = scanner.nextLine();

        // === CAMPI CONDIZIONALI ===
        Integer utenze = null;
        Integer animali = null;
        Integer bagnoPrivato = null;
        Integer locali = null;
        Integer piani = null;
        Integer giardino = null;
        String genereSpecifico = null;

        if (tipoAlloggio.equals("Appartamento")) {
            System.out.print("Utenze (0=no, 1=si): ");
            utenze = scanner.nextInt();

            System.out.print("Animali (0=no, 1=si): ");
            animali = scanner.nextInt();

            System.out.print("Bagno Privato (0=no, 1=si): ");
            bagnoPrivato = scanner.nextInt();

            System.out.print("Locali: ");
            locali = scanner.nextInt();

            System.out.print("Piani: ");
            piani = scanner.nextInt();

            // Giardino è NULL per Appartamento
            giardino = null;
            genereSpecifico = null;

        } else if (tipoAlloggio.equals("Villa")) {
            System.out.print("Utenze (0=no, 1=si): ");
            utenze = scanner.nextInt();

            System.out.print("Animali (0=no, 1=si): ");
            animali = scanner.nextInt();

            System.out.print("Bagno Privato (0=no, 1=si): ");
            bagnoPrivato = scanner.nextInt();

            System.out.print("Locali: ");
            locali = scanner.nextInt();

            System.out.print("Piani: ");
            piani = scanner.nextInt();

            System.out.print("Giardino (0=no, 1=si): ");
            giardino = scanner.nextInt();

            // Genere_Specifico è NULL per Villa
            genereSpecifico = null;

        } else if (tipoAlloggio.equals("Camera Singola")) {
            System.out.print("Bagno Privato (0=no, 1=si): ");
            bagnoPrivato = scanner.nextInt();

            System.out.print("Genere Specifico (0=no, oppure Uomo/Donna/Misto): ");
            scanner.nextLine();
            genereSpecifico = scanner.nextLine();
            if (genereSpecifico.equals("0")) {
                genereSpecifico = null;
            }

            // Per Camera Singola, questi sono NULL
            utenze = null;
            animali = null;
            locali = null;
            piani = null;
            giardino = null;
        }

        scanner.nextLine(); // Consuma newline rimanente

        System.out.print("ID Città: ");
        int idCitta = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Email Host: ");
        String emailHost = scanner.nextLine();

        OperationsDatabase.aggiungiAlloggio(nome, via, numeroCivico, tipoAlloggio, metriQuadri,
                maxOspiti, costo, descrizione, foto, utenze, animali,
                bagnoPrivato, genereSpecifico, locali, piani, giardino,
                idCitta, emailHost);
    }
    
    // OP4 - Aggiungi Servizio
    private static void aggiungiServizio(Scanner scanner) {
        System.out.println("\n--- AGGIUNGI SERVIZIO (OP4) ---");
        
        System.out.print("ID Alloggio: ");
        int idAlloggio = scanner.nextInt();
        
        scanner.nextLine();
        System.out.print("Nome Servizio: ");
        String nomeServizio = scanner.nextLine();
        
        OperationsDatabase.aggiungiServizio(idAlloggio, nomeServizio);
    }
    
    // OP5 - Modifica Locali
    private static void modificaLocali(Scanner scanner) {
        System.out.println("\n--- MODIFICA LOCALI (OP5) ---");
        
        System.out.print("ID Alloggio: ");
        int idAlloggio = scanner.nextInt();
        
        System.out.print("Nuovo Numero di Locali: ");
        int nLocali = scanner.nextInt();
        
        scanner.nextLine();
        
        OperationsDatabase.modificaLocali(idAlloggio, nLocali);
    }
    
    // OP7 - Stampa Professionisti per Agenzia
    private static void stampaProfessionisti(Scanner scanner) {
        System.out.println("\n--- STAMPA PROFESSIONISTI AGENZIA (OP7) ---");
        
        System.out.print("Nome Agenzia: ");
        String nomeAgenzia = scanner.nextLine();
        
        OperationsDatabase.stampaProfessionistiAgenzia(nomeAgenzia);
    }
    
    // OP10 - Ricerca Alloggi Disponibili
    private static void ricercaAlloggiDisponibili(Scanner scanner) {
        System.out.println("\n--- RICERCA ALLOGGI DISPONIBILI (OP10) ---");
        
        System.out.print("Data Inizio (YYYY-MM-DD): ");
        String dataInizio = scanner.nextLine();
        
        System.out.print("Data Fine (YYYY-MM-DD): ");
        String dataFine = scanner.nextLine();
        
        System.out.print("Numero Ospiti: ");
        int numeroOspiti = scanner.nextInt();
        
        scanner.nextLine();
        
        OperationsDatabase.ricercaAlloggiDisponibili(dataInizio, dataFine, numeroOspiti);
    }
}
