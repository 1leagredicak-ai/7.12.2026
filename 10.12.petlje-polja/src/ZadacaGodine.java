import java.util.Scanner;

public class ZadacaGodine {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] godina = new int[7];
        for (int i = 0; i < godina.length; i++) {
            System.out.print("Unesi  " + (i + 1) + ". godinu:");
            godina[i] = sc.nextInt();

        }
        System.out.println("provjera?");
        for (int g : godina) {
            if ((g % 4 == 0 && g % 100 != 0) || g % 400 == 0) {
                System.out.println(g + "  je prijestupna");
            } else {
                System.out.println(g + "  nije prijestupna");
            }
        }
        sc.close();
    }

        }


