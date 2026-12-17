public class Maths{
    public static void main(String [] args){
    // max & min
        int a = 66;
        int b = 70;
        System.out.println(Math.max(a,b));// print large value
        System.out.println(Math.min(a,b));//print small value
    // square root 
        System.out.println(Math.sqrt(100));// 10.0
    //Power
        int c = 3;
        int d = 4;
        System.out.println(Math.pow(c,d)); // 81.0
    //absolute 
        System.out.println(Math.abs(-9.88));//print positive value :9.88
//Rounding Methods
    // round,ceil,floor
        System.out.println(Math.round(7.8)); // round the value
        System.out.println(Math.ceil (6.3)); // rounds up like 6.3 convert 7
        System.out.println(Math.floor(3.9)); //rounds down like 3.9 convert 3
//Math.random() returns a double even you give int
    //Random : 0.0 to 0.99
        System.out.println(Math.random());
    // Specific range like 0.0 to 9.99
        System.out.println(Math.random() * 10);
    // Specific type like int : (int)(Math.random() * range);
        System.out.println((int)(Math.random() * 100));
    //Starts from specific number 
        System.out.println((int)(Math.random() * 100) + 1);






    }
}