public class Concatenation{
    public static void main(String[] args){
    // concatenate 2 names
        String firstName = "Sushmitha";
        String secondName = "Anjali";
        System.out.println(firstName + " " + secondName);
    // concatenate 1 text and 1 variable
        String  text = "This is Amazing";
        System.out.println("Wow! " + text);
    // concatenate 1 number and 1 text = output is String
        String name ="John";
        int age = 19;
        System.out.println("I am " + name + " And I was " + age + " years old.");
    // concatenate in another method :concat()
        String result = "The clever brown fox";
        String result1 = " quickly jumped";
        String result2 = " over the lazy dog."; 
        System.out.println(result.concat(result1));
        //concat() chain
        System.out.println(result.concat(result1).concat(result2));
    }
}