public class TypeCasting{
    public static void main(String [] args){
        // Widening Casting : automatic
        // int to double
        int myInt = 16;
        double myDouble = myInt;
        System.out.println(myInt);
        System.out.println(myDouble);
        // char to int
        char ch = 'A';
        int myInt1 = ch;
        System.out.println(ch);
        System.out.println(myInt1);

        //Norrowing  Casting : manual
        // float to int
         float myFloat = 23.66f;
         int myInt2 = (int)myFloat;
         System.out.println(myFloat);
         System.out.println(myInt2);
         //double to int
         double myDouble1 = 77.88;
         int myInt3 = (int) myDouble1;
         System.out.println(myDouble1);
         System.out.println(myInt3);

    }
}