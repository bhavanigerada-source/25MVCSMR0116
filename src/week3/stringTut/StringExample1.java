package week3.stringTut;

public class StringExample1 {
    public static void main(String[] args) {

//        String a="bhavani";
//        String b = new String("bhavani");
//        System.out.println(a);

//        String a = new String("bhavani");
//        String b = new String("bhavani");     (heap)
//        System.out.println(a == b);

//        String a = "bhavani";
//        String b = "bhavani";                 (scp)
//        System.out.println(a.equals(b));

        String a = "bhavani";
        String b = new String("bhavani");
//        System.out.println(a == b);
        System.out.println(a.equals(b));



    }
}
/*
String is immutable, it creates new object
2ways to create object

1) string literal
2)New Keyword

==checks address reference
.equal checks content value
 */
