import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Creo lo scanner
        Scanner tastiera = new Scanner(System.in);

        int scelta = 0;

        // Creo la lista
        ArrayList<String> lista = new ArrayList<String>();

        do {
            // Pulisce lo schermo per tenere tutto centrato e ordinato
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Menu principale centrato visivamente
            System.out.println("\t=========================================");
            System.out.println("\t        GESTORE DI IMPEGNI v1.0         ");
            System.out.println("\t=========================================");
            System.out.println("\t  1. Aggiungi una task");
            System.out.println("\t  2. Visualizza le task");
            System.out.println("\t  3. Rimuovi una task");
            System.out.println("\t  4. Esci");
            System.out.println("\t=========================================");
            System.out.print("\t  Scegli un'opzione (1-4): ");
                        
            while (true) {
                try {
                    scelta = tastiera.nextInt();
                    tastiera.nextLine(); // Consuma il fine riga (invio)
                    break; // Se è un numero valido, esce dal ciclo while e prosegue allo switch
                } catch (java.util.InputMismatchException e) {
                    System.out.print("\t  [!] Errore: devi inserire un numero! Riprova: ");
                    tastiera.nextLine(); // Svuota il buffer per eliminare la stringa errata
                }
            }

            // Pulisce lo schermo prima di mostrare il contenuto dell'opzione scelta
            System.out.print("\033[H\033[2J");
            System.out.flush();

            switch(scelta) {
                case 1: 
                    System.out.println("\t=========================================");
                    System.out.println("\t             AGGIUNGI TASK               ");
                    System.out.println("\t=========================================");
                    System.out.print("\t  Inserisci la task: "); 
                    String task = tastiera.nextLine();
                    lista.add(task);
                    System.out.println("\n\t  [+] Task aggiunta con successo!");
                    System.out.println("\t=========================================");
                    break;
               
                case 2: 
                    System.out.println("\t=========================================");
                    System.out.println("\t             LE TUE TASK                 ");
                    System.out.println("\t=========================================");
                    if (lista.isEmpty()) {
                        System.out.println("\t  Non ci sono task al momento.");
                    } else {
                        for (int i = 0; i < lista.size(); i++) {
                            int indice = i + 1;
                            System.out.println("\t  " + indice + ")    " + lista.get(i)); 
                        }
                    }
                    System.out.println("\t=========================================");
                    break;

                case 3: 
                    System.out.println("\t=========================================");
                    System.out.println("\t             RIMUOVI TASK                ");
                    System.out.println("\t=========================================");

                    if (lista.isEmpty()) {
                        System.out.println("\t  La lista è vuota. Nulla da rimuovere.");
                    } else {
                        // Mostra le task presenti
                        System.out.println("\t  Queste sono le task presenti:\n");
                        for (int i = 0; i < lista.size(); i++) {
                            int indice = i + 1;
                            System.out.println("\t  " + indice + ")    " + lista.get(i));
                        }
                        System.out.println("\t-----------------------------------------");
                        
                        int indice_task = -1;
                        while (true) {
                            System.out.print("\t  Inserisci il numero della task da rimuovere: ");
                            try {
                                indice_task = tastiera.nextInt() - 1;
                                tastiera.nextLine(); // Consuma il fine riga
                                break;
                            } catch (java.util.InputMismatchException e) {
                                System.out.println("\t  [!] Errore: Inserisci un numero valido!");
                                tastiera.nextLine(); // Svuota il buffer
                            }
                        }

                        System.out.println("\t-----------------------------------------");
                        if (indice_task >= 0 && indice_task < lista.size()) {
                            String rimossa = lista.remove(indice_task);
                            System.out.println("\t  [-] La task rimossa è: " + rimossa);
                        } else {
                            System.out.println("\t  [!] Il valore inserito non è valido.");
                        }
                    }
                    System.out.println("\t=========================================");
                    break;

                case 4:
                    System.out.println("\t=========================================");
                    System.out.println("\t  Grazie per aver usato il Gestore Task! ");
                    System.out.println("\t  Arrivederci!                           ");
                    System.out.println("\t=========================================");
                    break;
                    
                default:
                    System.out.println("\t=========================================");
                    System.out.println("\t  [!] L'opzione inserita non è valida.   ");
                    System.out.println("\t=========================================");
            }

            if (scelta != 4) { 
                System.out.print("\n\tPremi INVIO per continuare...");
                tastiera.nextLine(); 
            }

        } while (scelta != 4);

        tastiera.close();
    }
}