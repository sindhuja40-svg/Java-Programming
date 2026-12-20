public class Break{
    public static void main(String[]args){
//BREAK:The break statement can also be used to jump out of a loop.
    //Using for loop
       for(int i = 0; i <= 10; i++){
          if(i == 8){
            break;
        }
           System.out.println(i);
       }
    //Using While loop
       int x = 0;
       while(x <= 5){
          if(x == 2){
            break;
        }
          System.out.println(x);
          x++;
       }
    //Combine Break and Continue
        for(int n = 90; n <=100; n++){
            if(n == 95){
                continue;
            }
            if(n == 99){
                break;
            }
            System.out.println(n);
        }













    }
}