package week3;

/*
string is Immutable, it creates new object
2 ways to create object:
1)string literal
2)new Keyword
== check address reference.equals checks content value
 */

public class StringEx {
    public static void main(String[] args) {

        String s = "BISWAJIT";
        s.concat("BEHERA");
        String a= new String("ZORO");
        System.out.println(s = a);
        System.out.println(s == a);
    }
}
