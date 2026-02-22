import java.security.MessageDigest;

public class Blocco {

    public String hashCorrente;
    public String hashPrecedente;
    public String dati;
    public long timestamp;
    public int nonce;  // numero che cambia durante il mining

    // Costruttore
    public Blocco(String dati, String hashPrecedente) {
        this.dati = dati;
        this.hashPrecedente = hashPrecedente;
        this.timestamp = System.currentTimeMillis();// tempo attuale
        this.hashCorrente = calcolaHash();// primo calcolo hash
    }

    // Calcolo hash SHA-256
    public String calcolaHash() {
        // concatenazione
        String input = hashPrecedente + timestamp + nonce + dati;
        String hash = "";

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(input.getBytes());

            StringBuilder builder = new StringBuilder();
            // trasformo i byte in stringa esadecimale
            for (byte b : bytes) {
                builder.append(String.format("%02x", b));
            }

            hash = builder.toString();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return hash;
    }

    // Proof of Work
    public void minaBlocco(int difficolta) {

        // creo una stringa nel mio caso tipo "0000"
        String target = new String(new char[difficolta]).replace('\0', '0');

        while (!hashCorrente.substring(0, difficolta).equals(target)) {
            nonce++; // cambio il nonce
            hashCorrente = calcolaHash();// ricalcolo hash
        }

        System.out.println("Blocco minato: " + hashCorrente);
    }
}