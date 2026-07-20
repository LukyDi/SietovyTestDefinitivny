import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        System.out.println(" === Štartuje OOP SIEŤOVÝ TEST ===");

        int pocetOK = 0;
        int pocetChyb = 0;

        try {
            Path cestaKSuboru = Path.of("zariadenia.txt");

           //načítanie dát
            var riadky = Files.readAllLines(cestaKSuboru);

            for (var riadok : riadky) {
                String[] casti = riadok.split(";");
                if (casti.length < 2) continue;// preskočí prázdne riadky

                Zariadenie stroj = new Zariadenie(casti[0],casti[1]);
                stroj.skontrolujStav();
                stroj.vypisStav();

                if (stroj.isJeOnline()){
                    pocetOK++;
                }else {
                    pocetChyb++;
                }
              }
        } catch (IOException e) {
            System.out.println("[CHYBA] Problém zo súborom: " + e.getMessage());
        }
        //Záverečný report pre manažment

        System.out.println("\n==========================");
        System.out.println("   CELKOVÝ VÝSLEDOK TESTU   ");
        System.out.println("Aktívne zariadenia:    " + pocetOK);
        System.out.println("Nedostupné zariadenia: " + pocetChyb);
        System.out.println("==========================\n");
    }
}
