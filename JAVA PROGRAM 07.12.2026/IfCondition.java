public class IfCondition{
      public static void main(String [] args){
// if: to specify a block of code to be executed,if the specific condition is true
// if statement works hand-in-hand with boolean values :true or false
    //boolean variables
          boolean isGood =true;
          if(isGood){
                System.out.println("Good is true");   
          }
          boolean isLightOn =false;
          if(isLightOn){
                System.out.println("The Light is On"); // This will not be printed
          }
    // boolean expression:Comparison Operator
          if (12 > 5){
              System.out.println("12 is greater than 5");// directly give values Inside if
          }
          int a = 5;
          int b =10;
          if(a <= b){
               System.out.println("A is less than B");// Declare variables with values Outside if
          }
    // Without curly braces{},but the Safe way:To avoid mistakes, always use curly braces { }.
          int x = 10;
          int y = 10;
          if(x == y)
              System.out.println("X is equal to Y"); // Without braces, only the first line after the if belongs to it.
              System.out.println("Because X and Y are both is 10"); // Not belongs to if,but prints because it is outside the if.

      
      }
}