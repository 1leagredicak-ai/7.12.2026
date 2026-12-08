import java.util.Scanner;

public class UnosKonzola {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("unesi prvi broj");
        int a=sc.nextInt();
        System.out.println("unesi drugi broj");
        int b=sc.nextInt();

        System.out.println("Prvi broj je:  "+a+", a drugi broj:"+b);
        System.out.println("zbroj brojeva: "+(a-b));

    }
}
