public class ArithmeticOperator{
    public static void main(String [] args){
         int a =50;
         int b =2;

         System.out.println("Addition " + (a+b));
         System.out.println("Subtraction " + (a-b));
         System.out.println("Multiplication " + (a*b));
         System.out.println("Division " + (a/b));
         System.out.println("Modulus " + (a%b));

         System.out.println("Pre-Increment & Decrement " + (++b) + (--b)); // increment/ decrement first by 1 then add 
         System.out.println("Post-Increment & Decrement " + (b++) + (b--)); /* print the value first and then increment/decrement by 1, 
        value changed but print previous value*/
         System.out.println("Pre-Decrement " + (--a));
         System.out.println("Post-Decrement " + (a--));

    }
}