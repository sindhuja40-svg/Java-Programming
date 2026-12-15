// Var keyword is used in ArrayList,HashMap,java 10(2018)
public class Var{
    public static void main(String [] args){
        var x = 10; // var is take x as integer 
        var name = "Mukesh"; // var is take name as string
        var f = 10.55f; // var is take f as float
        var d =9.99; // var is take d as double

        var y; //  var Keyword cannot declare variable without value

        var a= 13;
        a = 20;// change same type
        var a="Hi"; // same variable name cannot be used for different data type 

        System.out.println(x);
        System.out.println(name);
        System.out.println(f);
        System.out.println(d);
        System.out.println(a);
    }
}