import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    String test="ovo je test";
     String test1="\tdanas he srijeda\n";
     String test2 = "\u0044anas je srijeda!";
        System.out.println(test+  test1+  test2);
        System.out.println("duljina stringa:"+test.length());
        System.out.println("znak na indeksu:"+ test.charAt(0));
        System.out.println("gdje se nalazi znak "+test.indexOf("t"));
        System.out.println("ends with  "+test.endsWith("t"));
        System.out.println("Ends with-1:  " + test.endsWith("a!"));
        System.out.println("Pretvori u velika slova:  " + test.toUpperCase());
        System.out.println("Pretvori u mala slova:  " + test.toLowerCase());
        System.out.println("uklanjanje razmaka"+ test.trim());
        System.out.println(" razdvajanje stringa" + test.split("\\t"));
        System.out.println("usporedba stringa"+ test == test1);
        System.out.println("Usp str:"+test1.equals(test2));
        String rijec="lea";
        String rijec1=new String("lea");
        System.out.println(rijec);
        System.out.println(rijec1);
        System.out.println("usporedba stringa"+ rijec == rijec1);
        System.out.println("Usp str:"+rijec.equals(rijec1));

    }
}