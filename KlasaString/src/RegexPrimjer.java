public class RegexPrimjer {
    public static void main(String[] args) {
        String text= "hh ee  lll ooo";
  //      String[] znakovi= text.split(" ");
        String[] znakovi= text.split("\\s");
        for(String s:znakovi){
            System.out.println(s);
        }




    }
}
