public class ElseIf{
    public static void main(String []args){
//else if : to specify a new condition to test if the first condition is false.
    //More than 2 condiitons use else if and useful for comparison operator 
        int workTime = 10;
        if(workTime > 15){
             System.out.println("Work Time is extended Today");   
        }else if(workTime <= 10){
             System.out.println("Work Time is normal");
        }else{
             System.out.println("Work Time is reduced Today");
        }
    //another example
        int weather = 2;
        if(weather == 1){
             System.out.println("It's Raining");
        }else if(weather == 2){
             System.out.println("It' Cool");
        }else{
             System.out.println("It's Warm");
        }
    }
}