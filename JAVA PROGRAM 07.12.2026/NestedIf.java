public class NestedIf{
    public static void main(String [] args){
/*NestedIf :if statement inside another if. This is called a nested if statement.
A nested if lets you check for a condition only if another condition is already true. */
    //If 
        int myAge = 19;
        int votingAge = 18;
        if(myAge >= votingAge){
            System.out.println("Eligible for voting");//if it is ture go to next if
            if(18 == votingAge){
                 System.out.println("Both are equal");
            }
        }
    //If-else
        int age = 30;
        boolean isCitizen = true;
        if(age >= 18){
            System.out.println("Eligible to vote");
            if(isCitizen){
               System.out.println("You are citizen ,so you can vote!");
        }else{
            System.out.println("You are not a citizen for this city");
        }
    }else{
        System.out.println("Not eligible to vote");
    }
    //Another example
        int a = 34;
        int b = 68;
        if(a > 35){
            System.out.println("34 is greater than 35");// if it is false no  one prints
            if(b >= 60){
                System.out.println("B is greater than or equal to 60");
            }
       }
    //Outside of nested-if
        System.out.println("The above example is not printed because the first if is false");
     }
}