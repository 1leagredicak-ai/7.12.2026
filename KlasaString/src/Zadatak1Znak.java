import java.util.Scanner;

public class Zadatak1Znak {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Unos:");

        String tekst =sc.nextLine();

        int slova = 0;
        int brojevi = 0;
        int ostali = 0;

        for (int i = 0; i < tekst.length(); i++) {
            char znak = tekst.charAt(i);

            if (Character.isLetter(znak)) {
                slova++;
            } else if (Character.isDigit(znak)) {
                brojevi++;
            } else {
                ostali++;
            }
        }

        System.out.println("Slova: " + slova);
        System.out.println("Brojevi: " + brojevi);
        System.out.println("Ostali znakovi: " + ostali);

        sc.close();


    }
}
