// LOOP:Loops can execute a block of code as long as a specified condition is true.
public class WhileLoop{
    public static void main(String [] args){
    //While Loop :The while loop repeats a block of code as long as the specified condition is true.
        int i =0; //i is counter variable ,it is short,traditional and stands for'index' and 'iterator'.
        while(i <= 10){
            System.out.println("i is " + i);
            i++; //Do not forget the condition (i++), otherwise the loop will never end!
          }
    //CountDown Example :Print "Blast off!" If the countdown reaches 0:
        int countdown = 5;
        while(countdown > 0){
            System.out.println(countdown);
            countdown--;// it is mandotary,otherwise the loop will never end!
          }
        System.out.println("Blast Off!!");
    //While Loop with false condition
        int a = 13;
        while(a <= 8){
            System.out.println(a);//if the condition is false,it never go inside the loop
            a++;
          } 
    //While loop with if else :Print "Order ready!" if the ticket number reaches 105:
        int ticketNumber = 99;
           while (ticketNumber <= 105){
                if(ticketNumber < 105){
                    System.out.println("Wait for Order");    
                }else{
                    System.out.println("Order Ready!");
                }
                ticketNumber++;
           }

    }
}