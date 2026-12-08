//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int a=30;
        System.out.println("+++primjeri uvjetovanja+++");
        System.out.println();

        //ako je izraz istinit ispisuje se blok naredbi u zagradi nakon izraza
   //
        //            //ako izraz u zagradi nije istinit, izvršava se else blok naredbi
        //            System.out.println("Broj " + a + " je manji od traženoga!");
        //        }    */
        //        //proširena if..else naredba
        if (a>30) {
            System.out.println("broj "+a+" veći od traženog");
        } else if(a==30){// provjera je li varijabla a jednaka (==) broju 30
            System.out.println("broj "+a+" je jednak 30");
        } else if(a==40){// provjera je li varijabla a jednaka (==) broju 30
            System.out.println("broj "+a+" je jednak 40");
        } else if(a==50){// provjera je li varijabla a jednaka (==) broju 30
            System.out.println("broj "+a+" je jednak 50");
        } else if(a==60){// provjera je li varijabla a jednaka (==) broju 30
            System.out.println("broj "+a+" je jednak 60");

        } else {
            System.out.println("broj a nije veći");
        }
            System.out.println("+++zad 1+++");
            System.out.println();

        int b=4;
            if(b<1) {
                System.out.println("Ne postoji ocjena manja od 1");
            }else if (b==1) {
                System.out.println("Ocjena  "+   b   + "  nedovoljan");
            }else if (b==2) {
                System.out.println("Ocjena  "+   b   + "dovoljan");
            }else if (b==3) {
                System.out.println("Ocjena  "+   b   + "  dobar");
            }else if (b==4) {
                System.out.println("Ocijena  "+   b   + " vrlo dobar");
            }else if (b==5) {
                System.out.println("Ocijena  "+   b   + "  odličan");
            }else {
                System.out.println("Netočno ste unijeli ocjenu");

            }
        int ocjena=0;
        System.out.println("Ocjena "+ ocjena +" je ");
        System.out.println("+++naredba SWITCH+++");
        switch (ocjena) {
            case 1:
                System.out.println("nedovoljan");
                break;
            case 2:
                System.out.println("dovoljan");
                break;
            case 3:
                System.out.println("dobar");
                break;
            case 4:
                System.out.println("vrlo dobar");
                break;
            case 5:
                System.out.println("odličan");
                break;
            default:
                System.out.println("nije upisana ispravna ocjena");
        }

        int brojevi=3;
        System.out.println("Ocjena "+ brojevi +" je xy");
        System.out.println("+++provjera parni/neparni brojevi do 5+++");
        switch (brojevi) {
            case 1:
            case 3:
            case 5:
                System.out.println("neparan broj");
                break;
            case 2:
            case 4:
                System.out.println("parni broj");
                break;

            default:
                System.out.println("nije upisana ispravna ocjena");
        }





        String dan="ponedjeljak";
        System.out.println("+++dani u tjednu+++");
        System.out.println("Navedeni dan "+ dan +" je..." );
        switch (dan) {
            case "ponedjeljak":
            case "utorak":
            case "srijeda":
            case "četvrtak":
            case "petak":
                System.out.println("radni dan");
                break;
            case "subota":
            case "nedjelja":
                System.out.println("vikend");
                break;
            default:
                System.out.println("provjerite jeste li upisali ispravni dan");
        }













        }
    }
