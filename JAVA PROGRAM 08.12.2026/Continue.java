public class Continue{
    public static void main(String[]args){
/*CONTINUE:The continue statement breaks one iteration (in the loop), 
if a specified condition occurs, and continues with the next iteration in the loop.*/
    //Using for loop
       for(int i = 0; i <= 7; i++){
          if(i == 3){
            continue;
          }
          System.out.println(i);
       }
    //Using While loop
       int n = 17;
       while(n <= 25){
         if(n == 20){
            n++; // this is used for existing loop otherwise, it is stucked inside loop and it gives before continue.
            continue;
         }
         System.out.println(n);
         n++;// it is mandatory for all time  
       }
    //Using for-each loop 
        String[] cars = {"Volva","BMW","Tata","Toyota","Hyundai","Maruti"};
        for(String car :cars){
            if( car == "Toyota"){
                continue;
            }
            if(car == "Hyundai"){
                break;
            }
            System.out.println(car);
        }
        









    }
}