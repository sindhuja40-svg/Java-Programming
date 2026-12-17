public class LogicalOperator{
    public static void main(String []args){
        int value = 75;
        System.out.println( value > 30 && value < 100);
        System.out.println(value > 75 || value < 80);
        System.out.println(!(value > 30 && value < 100));

        boolean positive = true;
        boolean negative = false;
        System.out.println(positive && negative);
        System.out.println(positive && !negative);
        System.out.println(positive || negative);
        System.out.println(!positive || negative);
        System.out.println(!positive);


    }
}