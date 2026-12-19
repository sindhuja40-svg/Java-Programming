public class IfElseEx{
    public static void main(String []args){
//Ex1:use if..else to "open a door"
    int doorCode = 1011;
    if(doorCode == 1011){
        System.out.println("The door is open");
    }else{
        System.out.println("The door remains closed");
    }
//Ex2:find out if a number is positive or negative
     int number = 10;
     if(number > 0){
        System.out.println("Number is positive");
     }else if(number < 0){
        System.out.println("Number is negative");
     }else{
        System.out.println("Number is 0");
     }
//Ex3:Find out if a number is even or odd:
    int num = 67;
    if(num % 2 == 0){
        System.out.println(num + " is even");
    }else{
        System.out.println(num + " is odd");
    }

    }
}