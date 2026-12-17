import java.util.Scanner;

public class ZadatakUnatrag {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("upis reda teksta: ");
        String tekst = sc.nextLine();
        String[] rijeci = tekst.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = rijeci.length - 1; i >= 0; i--) {
            sb.append(rijeci[i]);
            if (i > 0) sb.append(" ");
        }
        System.out.println(sb);



    }
}
