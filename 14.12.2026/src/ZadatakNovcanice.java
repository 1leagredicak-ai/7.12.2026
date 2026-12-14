import java.util.Scanner;

public class ZadatakNovcanice {
    public static void main(String[] args) {


        int[] poljeNovcanica= new int[]{5,10,20,50,100,200,500};
        double[] poljeKovanica=new double[]{0.01,0.02,0.05,0.10,0.20,0.50,1,2};

        Scanner sc =new Scanner(System.in);
         System.out.print("Unesi cijenu:");
        String tekst = sc.next().replace(',', '.');   // da radi i 12,35 i 12.35
        double iznos = Double.parseDouble(tekst);
        int ostatak = (int) Math.round(iznos * 100);  // sve računamo u centima

        for (int i = poljeNovcanica.length - 1; i >= 0; i--){
            int apoen = poljeNovcanica[i] * 100;      // u centima
            int broj = ostatak / apoen;
            if (broj > 0) {
                    System.out.println(broj + " x " + poljeNovcanica[i] + " EUR");
                    ostatak = ostatak - broj * apoen;
                }
            }
        for (int i = poljeKovanica.length - 1; i >= 0; i--) {
            int apoen = (int) Math.round(poljeKovanica[i] * 100);  // u centima
            int broj = ostatak / apoen;
            if (broj > 0) {
                System.out.println(broj + " x " + poljeKovanica[i] + " EUR");
                ostatak = ostatak - broj * apoen;
            }
        }
    }
}
