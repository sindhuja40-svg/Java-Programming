public class StringBuilderEx{
    public static void main(String [] args){
    //Stringbuilder
        StringBuilder a = new StringBuilder("Hey");
        System.out.println(a);
    /* StringBuilder is used to change the text and 
    it is used for add,insert,replace,reverseand delete*/
    //Append text
        StringBuilder ex = new StringBuilder("Java ");
        ex.append("Programming");
        System.out.println(ex);
    //Append numbers
        StringBuilder num = new StringBuilder("java ");
        num.append(2);
        num.append(" Data Types");
        System.out.println(num);// we use like a.append(b).append(c)
    //Insert,Replace,Delete
        StringBuilder sb = new StringBuilder("Birds fly together");
        System.out.println(sb.insert(10,"south "));//insert(position, text)
        System.out.println(sb.replace(0,5,"Aeroplane"));//replace(start, end, text) 
        System.out.println(sb.delete(10,17));//delete(start, end)
    //Reverse text
        StringBuilder lan = new StringBuilder("Java");
        lan.reverse();
        System.out.println(lan);
    // Convert StringBuilder into String:toString()
        StringBuilder con = new StringBuilder("Sing the Song");
        String vert = con.toString();
        System.out.println(vert);    

    }
}