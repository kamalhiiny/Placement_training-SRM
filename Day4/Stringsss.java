package Day4;
import java.util.*;
public class Stringsss {
    static void main(String[] args) {
        String s1=new String("Java");
        StringBuffer s2=new StringBuffer("Python");
        StringBuilder s3 =new StringBuilder("Sql");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        String a="Java";
        String b=a;
        System.out.println("Before Modification");
        System.out.println(a);
        System.out.println(b);
        a=a.concat( " Lab");
        System.out.println("After Modification");
        System.out.println(a);
        System.out.println(b);

    }
}
