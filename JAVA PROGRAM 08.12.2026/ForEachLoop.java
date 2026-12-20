public class ForEachLoop{
    public static void main(String []args){
/*FOR-EACH : which is used  to loop through elements in an array.
Syntax:
    for (type variableName : arrayName) {
       // code block to be executed
    } */
    //integer values with for-each loop
        int[] numbers = {1,3,4,5,6,7};
        for(int num : numbers){
            System.out.println(num);//since you don't need a counter (like i < array.length).
        }
    //String using for-each loop
       String[] fruits = {"Banana","Apple","Kiwi","Orange","Mango","Cherry"};
       for(String fruit : fruits){
        System.out.println(fruit);
       }
    













    }
}