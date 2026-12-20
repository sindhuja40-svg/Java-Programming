public class NestedforLoop{
    public static void main(String []args){
/* NESTED-FOR:It is possible to place a loop inside another loop. This is called a nested loop.
The "inner loop" will be executed one time for each iteration of the "outer loop": */
    //Example
       for(int i = 0; i <= 3; i++){
        System.out.println("Outer Loop: "+ i);
           for(int j = 1; j <= 2; j++){
            System.out.println(" Inner Loop: " +j);
           }
       }
    //Multiplication Table
        for(int a = 1; a <= 5; a++){
          for(  int b = 1; b <= 2; b++){
            System.out.println(a * b + "");
        }
          System.out.println();/*WHY WE USE PRINTLN: println() :Can be empty because its job is to print a new line (like pressing Enter).
          print(): Cannot be empty because its job is to print something */
    }
    //Another Example
        for(int x = 1; x <= 2; x++){
            for(int y = 1; y <= 3; y++){
            System.out.println(x + "," + y + " ");
            }
        }











    }
}