import java.util.ArrayList;

public class Blockchain {

    public static ArrayList<Blocco> catena = new ArrayList<>();
    public static int difficolta = 4; // numero di zeri richiesti

    public static void main(String[] args) {

        // Blocco primo blocco
        catena.add(new Blocco("Blocco Genesi", "0"));

        System.out.println("Mining blocco 1...");
        aggiungiBlocco(new Blocco("Primo blocco", catena.get(catena.size() - 1).hashCorrente));

        System.out.println("Mining blocco 2...");
        aggiungiBlocco(new Blocco("Secondo blocco", catena.get(catena.size() - 1).hashCorrente));

        System.out.println("Mining blocco 3...");
        aggiungiBlocco(new Blocco("Terzo blocco", catena.get(catena.size() - 1).hashCorrente));

        // controllo  integrità
        System.out.println("\nBlockchain valida? " + catenaValida());

        // manomissione
        catena.get(1).dati = "Blocco modificato!";

        System.out.println("Dopo modifica...");
        System.out.println("Blockchain valida? " + catenaValida());
    }
    // Aggiunge un blocco alla catena
    public static void aggiungiBlocco(Blocco nuovoBlocco) {
        nuovoBlocco.minaBlocco(difficolta);
        catena.add(nuovoBlocco);
    }
    // Controlla se la blockchain è valida
    public static boolean catenaValida() {

        for (int i = 1; i < catena.size(); i++) {

            Blocco bloccoCorrente = catena.get(i);
            Blocco bloccoPrecedente = catena.get(i - 1);
            // controllo se l'hash è corretto
            if (!bloccoCorrente.hashCorrente.equals(bloccoCorrente.calcolaHash())) {
                return false;
            }
            // controllo collegamento tra blocchi
            if (!bloccoCorrente.hashPrecedente.equals(bloccoPrecedente.hashCorrente)) {
                return false;
            }
        }

        return true;
    }
}