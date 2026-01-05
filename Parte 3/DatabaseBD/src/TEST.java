import Database.OperationsDatabase;
import java.util.Scanner;

public class TEST {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean continua = true;

        while (continua) {
            System.out.println("\n╔════════════════════════════════════════════════════╗");
            System.out.println("║           SCEGLI OPERAZIONE DA TESTARE             ║");
            System.out.println("╚════════════════════════════════════════════════════╝");
            System.out.println("\n🎯 MENU PRINCIPALE:");
            System.out.println("1. Test OP1 - Registrazione Prenotazione Alloggio");
            System.out.println("2. Test OP2 - Prenotazione Esperienza");
            System.out.println("3. Test OP3 - Aggiunta di un nuovo alloggio");
            System.out.println("4. Test OP4 - Aggiunta servizio per alloggio");
            System.out.println("5. Test OP5 - Modifica locali appartamento");
            System.out.println("6. Test OP6 - Stampa prenotazioni registrate");
            System.out.println("7. Test OP7 - Stampa professionisti agenzia");
            System.out.println("8. Test OP8 - Stampa utenti e prenotazioni");
            System.out.println("9. Test OP9 - Alloggi gestiti da ogni host");
            System.out.println("10. Test OP10 - Ricerca alloggi disponibili");
            System.out.println("11. Test OP11 - Utenti con prenotazioni >= 30 giorni");
            System.out.println("12. Test OP12 - Rating medio degli host");
            System.out.println("13. Test OP13 - Classifica host per numero recensioni");
            System.out.println("14. Test OP14 - Alloggi che hanno ospitato >= 30 ospiti");
            System.out.println("15. Test OP15 - Utenti senza esperienze prenotate");
            System.out.println("0. Esci");

            System.out.print("\nScegli (0-15): ");
            int operazione = Integer.parseInt(sc.nextLine().trim());

            switch (operazione) {
                case 1:
                    testOP1(sc);
                    break;
                case 2:
                    testOP2(sc);
                    break;
                case 3:
                    testOP3(sc);
                    break;
                case 4:
                    testOP4(sc);
                    break;
                case 5:
                    testOP5(sc);
                    break;
                case 6:
                    testOP6(sc);
                    break;
                case 7:
                    testOP7(sc);
                    break;
                case 8:
                    testOP8(sc);
                    break;
                case 9:
                    testOP9(sc);
                    break;
                case 10:
                    testOP10(sc);
                    break;
                case 11:
                    testOP11(sc);
                    break;

                case 12:
                    testOP12(sc);
                    break;

                case 13:
                    testOP13(sc);
                    break;

                case 14:
                    testOP14(sc);
                    break;

                case 15:
                    testOP15(sc);
                    break;

                case 0:
                    continua = false;
                    System.out.println("\n👋 Arrivederci!");
                    break;
                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && operazione != 0) {
                System.out.print("\n🔄 Premere INVIO per tornare al menu...");
                sc.nextLine();
            }
        }

        sc.close();
    }

    // ========== TEST OP1 ==========
    static void testOP1(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║     TEST OP1 - REGISTRAZIONE PRENOTAZIONE         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE (tutto OK)");
            System.out.println("2. ❌ Test EMAIL INESISTENTE (deve dare errore)");
            System.out.println("3. ❌ Test ALLOGGIO INESISTENTE (deve dare errore)");
            System.out.println("4. 🔧 Test PERSONALIZZATO (inserisci i dati)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-4): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE con dati validi...");
                    OperationsDatabase.prenotazioneAlloggio(
                        "2026-09-01",
                        "2026-09-05",
                        2,
                        1,
                        "mario.rossi@example.com",
                        10.0
                    );
                    break;

                case 2:
                    System.out.println("\n❌ Test EMAIL INESISTENTE (deve dare errore)...");
                    OperationsDatabase.prenotazioneAlloggio(
                        "2026-09-01",
                        "2026-09-05",
                        2,
                        1,
                        "fake@example.com",
                        10.0
                    );
                    break;

                case 3:
                    System.out.println("\n❌ Test ALLOGGIO INESISTENTE (deve dare errore)...");
                    OperationsDatabase.prenotazioneAlloggio(
                        "2026-09-01",
                        "2026-09-05",
                        2,
                        999,
                        "mario.rossi@example.com",
                        10.0
                    );
                    break;

                case 4:
                    System.out.println("\n📝 INSERISCI I DATI DELLA PRENOTAZIONE:\n");
                    System.out.println("📧 Email disponibili nel DB:");
                    System.out.println("   - mario.rossi@example.com");
                    System.out.println("   - anna.bianchi@example.com");
                    System.out.println("   - john.smith@example.com");
                    System.out.println("   - laura.verdi@example.com");
                    System.out.println("   - pierre.dupond@example.com\n");
                    
                    System.out.println("🏠 Alloggi disponibili (ID 1-5):");
                    System.out.println("   1. B&B Centro Storico (€120/notte)");
                    System.out.println("   2. Monolocale Duomo (€95/notte)");
                    System.out.println("   3. Casa con giardino (€150/notte)");
                    System.out.println("   4. Stanza singola Colosseo (€65/notte)");
                    System.out.println("   5. Attico vista Duomo (€210/notte)\n");

                    System.out.print("Email utente: ");
                    String email = sc.nextLine().trim();

                    System.out.print("Data inizio (YYYY-MM-DD): ");
                    String dataInizio = sc.nextLine().trim();

                    System.out.print("Data fine (YYYY-MM-DD): ");
                    String dataFine = sc.nextLine().trim();

                    System.out.print("Numero ospiti: ");
                    int ospiti = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("ID Alloggio (1-5): ");
                    int idAlloggio = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Sconto percentuale (0-100): ");
                    double sconto = Double.parseDouble(sc.nextLine().trim());

                    OperationsDatabase.prenotazioneAlloggio(dataInizio, dataFine, ospiti, idAlloggio, email, sconto);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP2 ==========
    static void testOP2(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║     TEST OP2 - PRENOTAZIONE ESPERIENZA             ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE (tutto OK)");
            System.out.println("2. ❌ Test EMAIL INESISTENTE (deve dare errore)");
            System.out.println("3. ❌ Test ESPERIENZA INESISTENTE (deve dare errore)");
            System.out.println("4. 🔧 Test PERSONALIZZATO (inserisci i dati)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-4): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE con dati validi...");
                    OperationsDatabase.acquistaEsperienza(
                        "mario.rossi@example.com",
                        "EXP02"
                    );
                    break;

                case 2:
                    System.out.println("\n❌ Test EMAIL INESISTENTE (deve dare errore)...");
                    OperationsDatabase.acquistaEsperienza(
                        "fake@example.com",
                        "EXP01"
                    );
                    break;

                case 3:
                    System.out.println("\n❌ Test ESPERIENZA INESISTENTE (deve dare errore)...");
                    OperationsDatabase.acquistaEsperienza(
                        "mario.rossi@example.com",
                        "EXP999"
                    );
                    break;

                case 4:
                    System.out.println("\n📝 INSERISCI I DATI DELL'ESPERIENZA:\n");
                    System.out.println("📧 Email disponibili nel DB:");
                    System.out.println("   - mario.rossi@example.com");
                    System.out.println("   - anna.bianchi@example.com");
                    System.out.println("   - john.smith@example.com");
                    System.out.println("   - laura.verdi@example.com");
                    System.out.println("   - pierre.dupond@example.com\n");
                    
                    System.out.println("🎪 Esperienze disponibili:");
                    System.out.println("   - EXP01: Tour Colosseo (€49.90)");
                    System.out.println("   - EXP02: Degustazione vini (€59.00)");
                    System.out.println("   - EXP03: Street art a Milano (€39.00)");
                    System.out.println("   - EXP04: Passeggiata serale a Trastevere (€35.00)");
                    System.out.println("   - EXP05: Workshop di fotografia urbana (€70.00)\n");

                    System.out.print("Email utente: ");
                    String email = sc.nextLine().trim();

                    System.out.print("ID Esperienza: ");
                    String idEsperienza = sc.nextLine().trim();

                    OperationsDatabase.acquistaEsperienza(email, idEsperienza);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP3 ==========
    static void testOP3(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║        TEST OP3 - AGGIUNTA NUOVO ALLOGGIO         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE - Aggiunta VILLA");
            System.out.println("2. 🔧 Test PERSONALIZZATO (inserisci i dati)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-2): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE - Aggiunta VILLA...");
                    OperationsDatabase.aggiungiAlloggio(
                        "Villa Mediterranea",
                        "Via della Marina",
                        "42",
                        "Villa",
                        120.0,
                        6,
                        180.0,
                        "Splendida villa con vista mare e giardino privato",
                        "villa_med.jpg",
                        1,  // utenze
                        1,  // animali
                        1,  // bagnoPrivato
                        null,  // genereSpecifico (null per Villa)
                        4,  // locali
                        2,  // piani
                        1,  // giardino
                        1,  // idCitta (Roma)
                        "host.luca@example.com"
                    );
                    break;

                case 2:
                    System.out.println("\n📝 INSERISCI I DATI DEL NUOVO ALLOGGIO:\n");
                    System.out.println("🎯 Tipo alloggio: Appartamento, Villa, Camera Singola");
                    System.out.println("🏙️ Città: 1=Roma, 2=Milano, 3=Firenze");
                    System.out.println("👤 Host disponibili: host.luca@example.com, host.sara@example.com, host.giulia@example.com\n");
                    
                    System.out.print("Nome alloggio: ");
                    String nome = sc.nextLine().trim();

                    System.out.print("Via: ");
                    String via = sc.nextLine().trim();

                    System.out.print("Numero civico: ");
                    String numeroCivico = sc.nextLine().trim();

                    System.out.print("Tipo alloggio (Appartamento/Villa/Camera Singola): ");
                    String tipoAlloggio = sc.nextLine().trim();

                    System.out.print("Metratura (m²): ");
                    double metriQuadri = Double.parseDouble(sc.nextLine().trim());

                    System.out.print("Max ospiti (1-10): ");
                    int maxOspiti = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Costo per notte (€): ");
                    double costo = Double.parseDouble(sc.nextLine().trim());

                    System.out.print("Descrizione: ");
                    String descrizione = sc.nextLine().trim();

                    System.out.print("Foto (nome file): ");
                    String foto = sc.nextLine().trim();

                    System.out.print("Utenze (0/1/vuoto per null): ");
                    String utenzeStr = sc.nextLine().trim();
                    Integer utenze = utenzeStr.isEmpty() ? null : Integer.parseInt(utenzeStr);

                    System.out.print("Animali (0/1/vuoto per null): ");
                    String animaliStr = sc.nextLine().trim();
                    Integer animali = animaliStr.isEmpty() ? null : Integer.parseInt(animaliStr);

                    System.out.print("Bagno privato (0/1/vuoto per null): ");
                    String bagnoPStr = sc.nextLine().trim();
                    Integer bagnoPrivato = bagnoPStr.isEmpty() ? null : Integer.parseInt(bagnoPStr);

                    System.out.print("Genere specifico (Uomo/Donna/Misto/vuoto per null): ");
                    String genereSpecifico = sc.nextLine().trim();
                    if (genereSpecifico.isEmpty()) genereSpecifico = null;

                    System.out.print("Locali (numero/vuoto per null): ");
                    String localiStr = sc.nextLine().trim();
                    Integer locali = localiStr.isEmpty() ? null : Integer.parseInt(localiStr);

                    System.out.print("Piani (numero/vuoto per null): ");
                    String pianiStr = sc.nextLine().trim();
                    Integer piani = pianiStr.isEmpty() ? null : Integer.parseInt(pianiStr);

                    System.out.print("Giardino (0/1/vuoto per null): ");
                    String giardinoStr = sc.nextLine().trim();
                    Integer giardino = giardinoStr.isEmpty() ? null : Integer.parseInt(giardinoStr);

                    System.out.print("ID Città (1=Roma, 2=Milano, 3=Firenze): ");
                    int idCitta = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Email Host: ");
                    String emailHost = sc.nextLine().trim();

                    OperationsDatabase.aggiungiAlloggio(nome, via, numeroCivico, tipoAlloggio, metriQuadri, maxOspiti,
                        costo, descrizione, foto, utenze, animali, bagnoPrivato, genereSpecifico, locali, piani, giardino, idCitta, emailHost);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP4 ==========
    static void testOP4(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║      TEST OP4 - AGGIUNTA SERVIZIO PER ALLOGGIO     ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE (tutto OK)");
            System.out.println("2. ❌ Test ALLOGGIO INESISTENTE (deve dare errore)");
            System.out.println("3. ❌ Test SERVIZIO INESISTENTE (deve dare errore)");
            System.out.println("4. ❌ Test SERVIZIO DUPLICATO (deve dare errore)");
            System.out.println("5. 🔧 Test PERSONALIZZATO (inserisci i dati)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-5): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE con dati validi...");
                    OperationsDatabase.aggiungiServizio(2, "Colazione");
                    break;

                case 2:
                    System.out.println("\n❌ Test ALLOGGIO INESISTENTE (deve dare errore)...");
                    OperationsDatabase.aggiungiServizio(999, "Wi-Fi");
                    break;

                case 3:
                    System.out.println("\n❌ Test SERVIZIO INESISTENTE (deve dare errore)...");
                    OperationsDatabase.aggiungiServizio(1, "Servizio_Fantasma");
                    break;

                case 4:
                    System.out.println("\n❌ Test SERVIZIO DUPLICATO (deve dare errore)...");
                    // Aggiungi Wi-Fi due volte
                    OperationsDatabase.aggiungiServizio(1, "Wi-Fi");
                    OperationsDatabase.aggiungiServizio(1, "Wi-Fi");
                    break;

                case 5:
                    System.out.println("\n📝 INSERISCI I DATI DEL SERVIZIO:\n");
                    System.out.println("🏠 Alloggi disponibili (ID 1-5):");
                    System.out.println("   1. B&B Centro Storico");
                    System.out.println("   2. Monolocale Duomo");
                    System.out.println("   3. Casa con giardino");
                    System.out.println("   4. Stanza singola Colosseo");
                    System.out.println("   5. Attico vista Duomo\n");

                    System.out.println("📦 Servizi disponibili:");
                    System.out.println("   - Wi-Fi");
                    System.out.println("   - Colazione");
                    System.out.println("   - Parcheggio");
                    System.out.println("   - Navetta aeroporto\n");

                    System.out.print("ID Alloggio: ");
                    int idAlloggio = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Nome Servizio: ");
                    String nomeServizio = sc.nextLine().trim();

                    OperationsDatabase.aggiungiServizio(idAlloggio, nomeServizio);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP5 ==========
    static void testOP5(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║      TEST OP5 - MODIFICA LOCALI APPARTAMENTO       ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE (tutto OK)");
            System.out.println("2. ❌ Test ALLOGGIO INESISTENTE (deve dare errore)");
            System.out.println("3. ❌ Test TIPO NON APPARTAMENTO (deve dare errore)");
            System.out.println("4. ❌ Test LOCALI INVALIDI (deve dare errore)");
            System.out.println("5. 🔧 Test PERSONALIZZATO (inserisci i dati)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-5): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE con dati validi...");
                    OperationsDatabase.modificaLocali(1, 3);
                    break;

                case 2:
                    System.out.println("\n❌ Test ALLOGGIO INESISTENTE (deve dare errore)...");
                    OperationsDatabase.modificaLocali(999, 3);
                    break;

                case 3:
                    System.out.println("\n❌ Test TIPO NON APPARTAMENTO (deve dare errore)...");
                    // ID 2 è una Camera Singola secondo i dati
                    OperationsDatabase.modificaLocali(2, 3);
                    break;

                case 4:
                    System.out.println("\n❌ Test LOCALI INVALIDI (deve dare errore)...");
                    OperationsDatabase.modificaLocali(1, 0);
                    break;

                case 5:
                    System.out.println("\n📝 INSERISCI I DATI DELLA MODIFICA:\n");
                    System.out.println("🏠 Appartamenti disponibili (ID 1, 5):");
                    System.out.println("   1. B&B Centro Storico - 2 locali");
                    System.out.println("   5. Attico vista Duomo - 4 locali\n");

                    System.out.print("ID Alloggio: ");
                    int idAlloggio = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Nuovo numero di locali: ");
                    int nuoviLocali = Integer.parseInt(sc.nextLine().trim());

                    OperationsDatabase.modificaLocali(idAlloggio, nuoviLocali);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP6 ==========
    static void testOP6(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║       TEST OP6 - STAMPA PRENOTAZIONI REGISTRATE    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 📊 Visualizza tutte le prenotazioni");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n📊 Caricamento dati prenotazioni...");
                    OperationsDatabase.stampaPrenotazioni();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP7 ==========
    static void testOP7(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║   TEST OP7 - STAMPA PROFESSIONISTI AGENZIA         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE - TravelRoma");
            System.out.println("2. ✅ Test NORMALE - MilanoTour");
            System.out.println("3. ❌ Test AGENZIA INESISTENTE (deve dare errore)");
            System.out.println("4. 🔧 Test PERSONALIZZATO (inserisci nome agenzia)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-4): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE - TravelRoma...");
                    OperationsDatabase.stampaProfessionistiAgenzia("TravelRoma");
                    break;

                case 2:
                    System.out.println("\n✅ Test NORMALE - MilanoTour...");
                    OperationsDatabase.stampaProfessionistiAgenzia("MilanoTour");
                    break;

                case 3:
                    System.out.println("\n❌ Test AGENZIA INESISTENTE (deve dare errore)...");
                    OperationsDatabase.stampaProfessionistiAgenzia("AgenziaFantasma");
                    break;

                case 4:
                    System.out.println("\n📝 INSERISCI IL NOME DELL'AGENZIA:\n");
                    System.out.println("🏢 Agenzie disponibili:");
                    System.out.println("   - TravelRoma");
                    System.out.println("   - MilanoTour\n");

                    System.out.print("Nome Agenzia: ");
                    String nomeAgenzia = sc.nextLine().trim();

                    OperationsDatabase.stampaProfessionistiAgenzia(nomeAgenzia);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP8 ==========
    static void testOP8(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║         TEST OP8 - STAMPA UTENTI E PRENOTAZIONI    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 📊 Visualizza tutti gli utenti");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n📊 Caricamento dati utenti...");
                    OperationsDatabase.stampaUtenti();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP9 ==========
    static void testOP9(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║      TEST OP9 - ALLOGGI GESTITI DA OGNI HOST       ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 📊 Visualizza alloggi per host");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n📊 Caricamento dati alloggi per host...");
                    OperationsDatabase.stampaAlloggiHost();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP10 ==========
    static void testOP10(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║    TEST OP10 - RICERCA ALLOGGI DISPONIBILI         ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN TEST:");
            System.out.println("1. ✅ Test NORMALE - Ricerca con dati validi");
            System.out.println("2. ❌ Test DATE INVALIDE (inizio > fine)");
            System.out.println("3. ❌ Test OSPITI INVALIDI (0 ospiti)");
            System.out.println("4. 🔧 Test PERSONALIZZATO (inserisci i dati)");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-4): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n✅ Test NORMALE con dati validi...");
                    OperationsDatabase.ricercaAlloggiDisponibili("2026-09-01", "2026-09-05", 2);
                    break;

                case 2:
                    System.out.println("\n❌ Test DATE INVALIDE (inizio > fine)...");
                    OperationsDatabase.ricercaAlloggiDisponibili("2026-09-05", "2026-09-01", 2);
                    break;

                case 3:
                    System.out.println("\n❌ Test OSPITI INVALIDI (0 ospiti)...");
                    OperationsDatabase.ricercaAlloggiDisponibili("2026-09-01", "2026-09-05", 0);
                    break;

                case 4:
                    System.out.println("\n📝 INSERISCI I CRITERI DI RICERCA:\n");
                    System.out.println("📅 Date disponibili: da 2026-09-01 in poi");
                    System.out.println("👥 Ospiti: 1-10");
                    System.out.println("🏠 Alloggi disponibili con capacità varia\n");

                    System.out.print("Data inizio (YYYY-MM-DD): ");
                    String dataInizio = sc.nextLine().trim();

                    System.out.print("Data fine (YYYY-MM-DD): ");
                    String dataFine = sc.nextLine().trim();

                    System.out.print("Numero ospiti: ");
                    int numeroOspiti = Integer.parseInt(sc.nextLine().trim());

                    OperationsDatabase.ricercaAlloggiDisponibili(dataInizio, dataFine, numeroOspiti);
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP11 ==========
    static void testOP11(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║   TEST OP11 - UTENTI CON PRENOTAZIONI >= 30 GG    ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 👤 Visualizza utenti con >= 30 giorni di prenotazioni");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n👤 Caricamento utenti con >= 30 giorni di prenotazioni...");
                    OperationsDatabase.stampaPrenotazioni30giorni();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP12 ==========
    static void testOP12(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║    TEST OP12 - RATING MEDIO DEGLI HOST             ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. ⭐ Visualizza rating medio di ogni host");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n⭐ Caricamento rating medi degli host...");
                    OperationsDatabase.stampaRatingHostMedio();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP13 ==========
    static void testOP13(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  TEST OP13 - CLASSIFICA HOST PER RECENSIONI        ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 🏆 Visualizza classifica host per numero recensioni");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n🏆 Caricamento classifica host...");
                    OperationsDatabase.stampaClassificaHost();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP14 ==========
    static void testOP14(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║  TEST OP14 - ALLOGGI CHE HANNO OSPITATO >= 30 GG  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 🏠 Visualizza alloggi che hanno ospitato >= 30 ospiti");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n🏠 Caricamento alloggi con >= 30 ospiti...");
                    OperationsDatabase.stampaAlloggi30Ospiti();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }

    // ========== TEST OP15 ==========
    static void testOP15(Scanner sc) {
        boolean continua = true;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║ TEST OP15 - UTENTI SENZA ESPERIENZE PRENOTATE      ║");
        System.out.println("╚════════════════════════════════════════════════════╝");

        while (continua) {
            System.out.println("\n📋 SCEGLI UN'AZIONE:");
            System.out.println("1. 👤 Visualizza utenti senza esperienze prenotate");
            System.out.println("0. Indietro");

            System.out.print("\nScegli (0-1): ");
            int scelta = Integer.parseInt(sc.nextLine().trim());

            switch (scelta) {
                case 1:
                    System.out.println("\n👤 Caricamento utenti senza esperienze...");
                    OperationsDatabase.stampaUtentisenzaEsperienza();
                    break;

                case 0:
                    continua = false;
                    break;

                default:
                    System.out.println("❌ Scelta non valida!");
            }

            if (continua && scelta != 0) {
                System.out.print("\n🔄 Premere INVIO per continuare...");
                sc.nextLine();
            }
        }
    }
}