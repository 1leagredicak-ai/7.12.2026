public class PetljaWhile {
    public static void main(String[] args) {


        int a = 4;
        System.out.println("Minus iza " + a--

        );
        int b = 20;
        System.out.println("Minus ispred " + --b);
/*        while (a <= 30) {
            System.out.println(a);
            a++; //povećaj vrijednost varijable za 1
            a+=2 ili a = a + 2
        }  */
        while (a > 10) {
            System.out.println(a);
            a--; //smanji vrijednost varijable za

        }

        // do while
        int c=11;
        System.out.println("petlja do while");
        do{//prvo ispisuje nešto pa onda provjerava , uvijek se barem jednom makar nije istinito
            System.out.println(c);
            c++;
        } while (c<10);
    }
}
