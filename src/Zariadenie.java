import java.io.IOException;
import java.net.InetAddress;


public class Zariadenie {
    // 1. Vlastnosti objektu (Atribúty )
    private final String nazov;
    private final String ip;
    private boolean jeOnline;

    // 2. Konštruktor - rodný list objektu (týmto objekt zakladáme)
    public Zariadenie(String nazov, String ip) {
        this.nazov = nazov;
        this.ip = ip;
        this.jeOnline = false;//Na začiatku predpokladáme, že nebeží
    }

    // 3. Schopnosť objektu(Metóda), zariadenie sa vie samo odtestovať
    public void skontrolujStav() {
        try {
            var adresa = InetAddress.getByName(this.ip);
            this.jeOnline = adresa.isReachable(2000);
        } catch (IOException e) {
            this.jeOnline = false;
        }
    }

    // 4.Pomocná metóda na pekný výpis informácií o zariadení
    public void vypisStav() {
        if (this.jeOnline) {
            System.out.printf("[OK] Zariadenie %s ma IP %s a FUNGUJE. %n", nazov, ip);
        } else
            System.out.printf("[WARN]Zariadenie %s ma IP %s a NEODPOVEDÁ. %n", nazov, ip);
    }

    // 5. Aby sme z vonku zistili, či je online
    public boolean isJeOnline() {
        return jeOnline;
    }
}