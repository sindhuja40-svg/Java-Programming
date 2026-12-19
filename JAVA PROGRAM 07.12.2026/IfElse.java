public class IfElse{
     public static void main(String []args){
// else : to specify a block of code to be executed, if the same condition is false
    // integer variables
          int value = 76;
          if(value >= 100){
             System.out.println("Value is greater than 100");// print condition is true
          }else{
             System.out.println("Value is less than 100");//print condition is false
        }
    // boolean variables
           boolean isCapital = false;
           if(isCapital){
                 System.out.println("Capital is true");
           }else{
                 System.out.println("Capital is false");// else does not have a condition.
           }
//Do not put a semicolon right after if (condition).
     /*A semicolon (;) right after if (condition) tells Java "do nothing" and 
finishes the if statement on the spot.Because the if is already over, the code inside { ... } 
always runs if the statement(if)is false ,and any else below it loses its matching if and causes a compile error.*/
           int age = 25;
           if(age <= 20);{ // but if is ends here because of semicolon(;)
                 System.out.println("Condition is true");
           } /*else{
                System.out.println("Condition is false"); //Error: else without if
          }
           */
     }
}