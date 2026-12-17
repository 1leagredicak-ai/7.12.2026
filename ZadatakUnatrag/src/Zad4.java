import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Zad4 {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Unesite tekst: ");
            String tekst = sc.nextLine().trim();

            if (tekst.isEmpty()) {
                System.out.println("Tekst je prazan.");
                return;
            }

            String[] rijeci = tekst.split("\\s+");

            int brojRijeci = 0;
            List<String> palindromi = new ArrayList<>();
            StringBuilder noviTekst = new StringBuilder();

            for (String rijec : rijeci) {
                // čišćenje: ostaju samo slova (miče zareze, točke, uskličnike...)
                String ociscena = rijec.replaceAll("[^\\p{L}]", "").toLowerCase();

                // preskačemo "riječi" koje nemaju nijedno slovo (npr. samo "-" ili "...")
                if (ociscena.isEmpty()) {
                    noviTekst.append(rijec).append(" ");
                    continue;
                }

                // i) brojanje riječi
                brojRijeci++;

                // ii) palindrom: čita se isto unaprijed i unatrag (barem 2 slova)
                String obrnuta = new StringBuilder(ociscena).reverse().toString();
                if (ociscena.length() > 1 && ociscena.equals(obrnuta)) {
                    palindromi.add(rijec.replaceAll("[^\\p{L}]", ""));
                }

                // iii) zamjena riječi koje počinju samoglasnikom s "Java"
                char prvo = ociscena.charAt(0);
                if ("aeiou".indexOf(prvo) != -1) {
                    noviTekst.append("Java");
                } else {
                    noviTekst.append(rijec);
                }
                noviTekst.append(" ");
            }

            System.out.println("\nBroj riječi: " + brojRijeci);

            if (palindromi.isEmpty()) {
                System.out.println("Palindromske riječi: nema");
            } else {
                System.out.println("Palindromske riječi: " + String.join(", ", palindromi));
            }

            System.out.println("Novi tekst: " + noviTekst.toString().trim());
        }
    }

