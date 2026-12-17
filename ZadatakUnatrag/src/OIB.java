import java.util.Scanner;

public class OIB {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String oib;

        //  traži unos dok nije točno 11 znamenki
        while (true) {
            System.out.println("Unesite OIB (11 znamenki): ");
            oib = sc.nextLine().trim();

            if (oib.length() != 11) {
                System.out.println("Greška: OIB mora imati točno 11 znamenki.");
            } else if (!oib.matches("\\d+")) {
                System.out.println("Greška: OIB smije sadržavati samo brojeve.");
            } else {
                break; // unos je ispravnog oblika, nastavljamo
            }
        }

        // Prvih 10 znamenki ulazi u izračun, 11. je kontrolna
        int ostatak = 0;

        for (int i = 0; i < 10; i++) {
            int znamenka = oib.charAt(i) - '0';

            if (i == 0) {
                // A) prva znamenka se zbraja s 10
                ostatak = znamenka + 10;
            } else {
                // E) sljedeća znamenka se zbraja s ostatkom iz koraka D
                ostatak = znamenka + ostatak;
            }

            // B) zbroj se dijeli s 10 (cjelobrojno), uzima se ostatak;
            //    ako je ostatak 0, zamjenjuje se s 10 (međuostatak)
            int medjuostatak = ostatak % 10;
            if (medjuostatak == 0) {
                medjuostatak = 10;
            }

            // C) međuostatak se množi s 2
            int umnozak = medjuostatak * 2;

            // D) umnožak se dijeli s 11, uzima se ostatak
            //    (F: koraci B, C, D i E ponavljaju se dok se ne potroše sve znamenke)
            ostatak = umnozak % 11;
        }

        // G) kontrolna znamenka = 11 - ostatak; ako je ostatak 1, kontrolna je 0
        int kontrolna = 11 - ostatak;
        if (kontrolna == 10) {
            kontrolna = 0;
        }

        int unesenaKontrolna = oib.charAt(10) - '0';

        System.out.println("Izračunata kontrolna znamenka: " + kontrolna);
        if (kontrolna == unesenaKontrolna) {
            System.out.println("OIB je ispravan.");
        } else {
            System.out.println("OIB nije ispravan.");
        }
    }
}
