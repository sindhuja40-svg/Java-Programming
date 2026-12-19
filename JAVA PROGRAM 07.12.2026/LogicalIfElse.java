public class LogicalIfElse{
    public static void main(String[] args){
//Logical Operator using if,if-else,else-if
    // AND(&&):both condition are true
        int num1 = 15;
        int num2 = 20;
        int num3 = 30;
        if(num1 < num2 && num3 > num1){
            System.out.println("AND :Both conditions are true");
        }
    //OR(||): Atleast One condition is true
        if(num1 >= num2 || num2 < num3){
            System.out.println("OR :Atleast One condition is true");
        }
    //NOT(!):Reverse
        if(!(num1 == 15)){
            System.out.println("NOT :Prints Reverse");
        }
        if(!(num2 > num3)){
            System.out.println("NOT :2 is greater than 3");
        }
//Boolean variables
        boolean isLoggin =true;
        boolean isAdmin =false;
        int securityLevel = 3;
        if( isLoggin && (!isAdmin || securityLevel <=2)){
            System.out.println("Access Granted");
        }else{
            System.out.println("Access Denied");
        }

    //Another example
        if(isLoggin && (isAdmin || securityLevel <=2)){
            System.out.println("Access Granted");
        }else{
            System.out.println("Access Denied");
        }

    }
}