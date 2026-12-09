// Print variables
public class PrintVar{
    public static void main(String [] args){
        // Print text + variable
        String name = "Jack";
        System.out.println("Hello " + name); //text=Hello

        //Print numbers
        int a=6;
        int b=7;
        System.out.println(a+b); //for numeric values , + performs mathematical operations

        //mixing text and numbers
        int r=9;
        int s=5;
        System.out.println("The sum of r and s is " + r + s);
        System.out.println("The sum of r and s is " + (r+s)); // Using BODMAS

    
    }
}