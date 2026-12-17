public class ComparisonOperator{
    public static void main(String [] args){
        int num1 = 20;
        int num2 = 30;
        
        System.out.println(num1 == num2); //false
        System.out.println(num1 ==20); //true
        System.out.println(num1 != num2); //true
        System.out.println(num2!=30); //false
        System.out.println(num1 < num2);  //true
        System.out.println(num1 > num2);  //false
        System.out.println(num2 >10); //true
        System.out.println(num1 <= num2);  //true
        System.out.println(num1 >= num2); //false
        
    }
}