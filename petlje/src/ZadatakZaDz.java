public class ZadatakZaDz {
    public static void main(String[] args){

        // 1) Zbroj svih parnih brojeva između 99 i 201
        int zbroj = 0;
        for (int i = 99; i <= 201; i++) {
            if (i % 2 == 0) {
                zbroj += i;
            }
        }
        System.out.println("Zbroj svih parnih brojeva između 99 i 201: " + zbroj);

        // 2) Množenje brojeva 44 i 55
        int umnozak = 44 * 55;
        System.out.println("Umnožak 44 i 55: " + umnozak);

        // s naprednom petljom (for-each)
        System.out.println("napredna petlja for");
        int[] brojevi = {44, 55};
        int umnozak2 = 1;
        for (int b : brojevi) {
            umnozak2 *= b;
        }
        System.out.println("Umnožak (foreach): " + umnozak2);
    }

    }

