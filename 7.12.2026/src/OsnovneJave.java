public class OsnovneJave {
    public static void main(String[] args) {
    //primitivni
        //cijeli
        byte a= 55;
        int b= 454;
        long  c= 111111L;
        //decimalni
        float d= 3.14f;
        double e= 3.14;
        //znakovni
        char f= 'a';
        char g='\u0042';
        //boolean
        boolean h=true;
        boolean i=false;

//        System.out.println(g);

        int baze = 5;
        int algoritmi = 4;
        int praktikum = 3;
        int osnove = 3;

//       int prosjek = (baze + algoritmi + praktikum + osnove)/4; //3,75 - rezultat 3
//       double prosjek = (baze + algoritmi + praktikum + osnove)/4;  // 3,75 - rezultat 3.0
        double prosjek =(double)(baze + algoritmi + praktikum + osnove)/4;  // 3,75 - rezultat 3.75
        System.out.println("Prosjek: " + prosjek);

        System.out.println("Broj pi: "+Math.PI);
        System.out.println("Kvadriranjem brojem 2: "+Math.pow(baze, 2));
        System.out.println("Kvadriranjem brojem 4: "+Math.pow(baze, 4));
        System.out.println("Korijen odr broja: "+Math.sqrt(b));

        // probati ispis apsolutne vrijendn abs, round

        float dec=3.5578f;
        System.out.println("Rješenje abs-a: "+Math.abs(d+prosjek));
        System.out.println("rješenje round-a: "+Math.round(dec));

    }
}
