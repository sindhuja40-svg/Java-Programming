public class Strings{
    public static void main(String [] args){
        String text = "Welcome to Java Programming";
        System.out.println(text);
    // String Length
        String content = "String is a collection of character";
        System.out.println(content.length());
    //More String Methods
        System.out.println(content.toUpperCase());
        System.out.println(content.toLowerCase());
    //Finding a Character in a String :indexOf()
       String name = "Sushmitha Anjali";
       System.out.println(name.indexOf("i"));
    //Access a Character in a String : charAt()
       System.out.println(name.charAt(7));
    // Comparing Strings
       String x = "Hello";
       String y = "Hello";
       String a = "Greetings";
       String b = "All";
       System.out.println(x.equals(y));
       System.out.println(a.equals(b));
    //Removing WhiteSpace
       String item = "  Clothes  ";
       System.out.println("[" + item + "]");
       System.out.println("[" + item.trim() + "]");


    }
}