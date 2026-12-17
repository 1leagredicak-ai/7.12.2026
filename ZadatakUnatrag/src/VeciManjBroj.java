import java.util.Scanner;

public class VeciManjBroj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Unesite broj niza: ");
        int n = Integer.parseInt(sc.nextLine());

        int[] niz = new int[n];

        System.out.println("Unesite " + n + " brojeva (svaki u novom retku):");
        for (int i = 0; i < n; i++) {
            niz[i] = Integer.parseInt(sc.nextLine());
        }

        int min = niz[0];
        int max = niz[0];

        for (int i = 1; i < n; i++) {
            if (niz[i] < min) {
                min = niz[i];
            }
            if (niz[i] > max) {
                max = niz[i];
            }
        }

        System.out.println("Najmanji broj: " + min);
        System.out.println("Najveći broj: " + max);
    }
}
