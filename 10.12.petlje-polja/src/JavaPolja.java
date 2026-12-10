import java.util.Arrays;

public class JavaPolja {
    public static void main(String[] args) {
        int[] brojevi = new int[5];
        brojevi[0] = 11;
        brojevi[1] = 22;
        brojevi[2] = 43;
        brojevi[3] = 55;
        brojevi[4] = 66;
        //  brojevi[5]=77;
        System.out.println("ispis sadržaja polja");
        for (int i : brojevi) {
            System.out.println(i);

        }

        int[] poljecijelihbrojeva = new int[]{2, 4, 6, 8, 10};
        int[] poljecijelihbrojeva1 = {21, 4, 36, 10, 2};
        System.out.println("ispis index polja");
        System.out.println("index 3." + poljecijelihbrojeva[3]);

        System.out.println("ispis vel");
        System.out.println("vel polja" + poljecijelihbrojeva1.length);

        System.out.println("sort polja");
            Arrays.sort(poljecijelihbrojeva1);
        for (int i : poljecijelihbrojeva1) {
            System.out.println(i);
        }
        System.out.println("***ispis unatrag*****");
        for(int i = poljecijelihbrojeva.length-1 ; i >= 0; i--) {
            System.out.println(poljecijelihbrojeva[i]);

        }

        System.out.println("***Metoda fill*****");
        Arrays.fill(poljecijelihbrojeva, 3);
        for (int i : poljecijelihbrojeva) {
            System.out.println(i);


            //DZ
            //Napišite program koji traži unos 7 vrijednosti godina, pohraniti vrijednosti u polje i nakon toga ispisuje jesu li te godine prijestupne ili ne.
            //Godina je prijestupna ako je djeljiva sa 4, nije djeljiva sa 100, osim ako je djeljiva sa 400.
        }
        }
    }

