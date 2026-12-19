public class TernaryIfElse{
    public static void main(String [] args){
/* Ternary Operator
Syntax : variable = (condition) ? expressionTrue : expressionfalse
There is also a short-hand if else, which is known as the ternary operator because it consists of 3 operands.
It can be used to replace multiple lines of code with a single line */
    /*int a = 5;
      if(a >= 2){
         System.out.println("Print 5");
      }else{
         System.out.println("Not Print");
      } */
    // Insead of using Ternary
      int time = 13;
      String result =(time >= 9) ? "Good Afternoon" : "Good Morning";
      System.out.println(result);
    // Give condition Inside the print
      int work = 8;
      System.out.println((work >= 9) ? "Extra Duty" : "Normal Duty");

// Nested Ternary : Use more than two possible outcomes
      int temperature = 25;
      String weather = (temperature < 0)? "Freezing" :(temperature <= 20)? "Cool" : "Warm";
      System.out.println("Weather " + weather);
     
    }
}