public class Operators{
    public static void main(String [] args){
    // add 2 numbers ,2 variables ,1 variable and 1 number
    int num1 = 10 + 20; // num1=30
    int num2= num1 + 3; // num2=33
    int num3 = num1 + num2; //num3=63
    System.out.println(num1);
    System.out.println(num2);
    System.out.println(num3);
    
    /* When dividing two integers in Java, the result will also be an integer. 
    For example, 10 / 3 gives 3. If you want a decimal result, use double values, like 10.0 / 3. */
    int a =10;
    int b= 3;
    int c = a / b;
    System.out.println(c);

    double x = 10.0;
    double y = 3.0;
    double z = x / y;
    System.out.println(z);
    }

}