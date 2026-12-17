public class NumSpecChar{
    public static void main(String [] args){
    // Numbers 
        int a = 12;
        int b = 34;
        int c = a+b;
        System.out.println(c);
    //Strings
        String x = "12";
        String y = "34";
        String z = x + y ;
        System.out.println(z);
    // 1 String and 1 number
        String u = "10";
        int v = 20;
        String w = u + v; 
        System.out.println(w); // text + no = text

    //Special Character: \"\", \'\',\\
        String word = "We are the so-called \"Vikings\" from the north.";
        System.out.println(word);
        String word2 = "It\'s awesome";
        System.out.println(word2);
        String word3 = "This is \\ called BackSpace";
        System.out.println(word3);
    // escape sequences:\n,\t,\b,\r,\f
        System.out.println("Hello\n World");
        System.out.println("Hello\t World");
        System.out.println("Hello\b World");
        System.out.println("Hello\r World");
        System.out.println("Hello\f World");

    }
}