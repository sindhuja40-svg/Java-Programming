public class AssignmentOperator{
    public static void main(String [] args){
        int a=50;
        
        System.out.println(a+=10); //a=60
        System.out.println(a-=5);  //a=55
        System.out.println(a*=2);  //a=110
        System.out.println(a/=2);  //a=55
        System.out.println(a%=25);  //a=5
        System.out.println(a&=3); //a=1
        System.out.println(a|=10);  //a=11
        System.out.println(a^=3); //a=8
        System.out.println(a>>=3); //a=1
        System.out.println(a<<=2);  //a=4
    
    }
}