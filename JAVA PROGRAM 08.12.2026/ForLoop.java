public class ForLoop{
    public static void main(String [] args){
//FOR LOOP:how many times you want to loop through a block of code.
    //Print 1 to 5
        for(int i = 1; i <= 5; i++){
            System.out.println(i);
        }
    //Print odd numbers
        for(int j = 1; j <= 10; j = j+2){
            System.out.println("ODD NUMBERS : " + j);  
        }
    //Calculate Sum
         int sum = 0;
         int n = 5;
         for(int i=1; i<=n; i++){
            sum = sum + i;
         }
         System.out.println("Sum of " + n + " is " + sum);
    //Coutndown
        for(int number = 5; number > 0; number --){
            System.out.println(number);
        }
    //for loop with false condition :will not be printed indie the loop
        for(int a = 5; a <= 2; a++){
            System.out.println(a);
        }
    //Multiplication Table
        int num = 3;
        for (int x = 1; x <= 5; x++){
            System.out.println(x + " * " + num + " = " + (x * num));
        }
    //Factorial of the number
        int fact = 1;
        int m = 6;
        for(int r = 1; r <= m; r++){
            fact = fact * r;
            System.out.println(fact);//you want all are prints  give inside 
        }
        System.out.println("Factorial of the "+ m + " is " + fact);
        
    }
}