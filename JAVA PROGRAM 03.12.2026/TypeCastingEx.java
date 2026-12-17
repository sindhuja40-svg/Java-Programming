/*Calculate the percentage of a user's score in relation to the maximum score in a game.
We use type casting to make sure that the result is a floating-point value, rather than an integer*/
public class TypeCastingEx{
    public static void main(String [] args){
        // int to double
        int maxScore = 500;
        int userScore = 345;
        //percentage = userScore / maxScore * 100;
        double percentage = (double)userScore / maxScore * 100;
        System.out.println("Percentage:" + percentage);
        // double to int 
        double maxScore1 = 500.0;
        double userScore1 = 345.0;
        int percentage1 = (int) (userScore1 / maxScore1 * 100.0d);
        System.out.println("Percentage:" + percentage1);
    }
}