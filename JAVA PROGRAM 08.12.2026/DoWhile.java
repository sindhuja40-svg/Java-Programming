public class DoWhile{
    public static void main(String [] args){
/* DO WHILE :The do/while loop is a variant of the while loop.
This loop will execute the code block once, before checking if the condition is true. */   
    int i = 0;
    do{
        System.out.println(i);
        i++;//Do not forget to increase the variable used in the condition (i++), otherwise the loop will never end!
    }while(i<=6);
//Do-while with false condition :The loop will always be executed at least once, even if the condition is false
     int f = 10;
     do{
        System.out.println(f);
        f++;
     }while(f <= 5);









    }
}