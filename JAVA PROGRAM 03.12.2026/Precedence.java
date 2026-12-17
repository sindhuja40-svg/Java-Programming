public class Precedence{
    public static void main(String [] args){
        //Order of calculation : (),*,/,%,+,-,<,>,>=,<=.==,!=,&&,||,=
        int num1 = 2 + 3 * 5; // * -first, + - second
        int num2 =(2 * 3) + 15; // ()-high priority 
        System.out.println(num1);
        System.out.println(num2);
       
        int a = 2 + 5 - 2; // same precedence(+,-) calculate left to right
        int b = 4 - 2 + 1;
        System.out.println(a);
        System.out.println(b);

        
    }
}