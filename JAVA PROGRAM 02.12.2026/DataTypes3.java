public class DataTypes3{
    public static void main(String[]args){
        int item =10;
        float costPerItem = 9.99f;
        float totalCost = item * costPerItem;
        char currency = '$';

        System.out.println(item);
        System.out.println("Cost per item: " + costPerItem + currency);
        System.out.println("Total Cost:"+ totalCost + currency);

        
    }
}