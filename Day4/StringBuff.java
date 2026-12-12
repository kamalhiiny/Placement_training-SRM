package Day4;
import java.util.*;
public class StringBuff {
    static void main(String[] args) {
        StringBuffer s = new StringBuffer("Hello Java");
        System.out.println(s.append("Program"));
        System.out.println(s.insert(2,"are"));
        System.out.println(s.deleteCharAt(0));
        System.out.println(s.delete(0,5));
        System.out.println(s.reverse());
        System.out.println(s.replace(1,2,"a"));
        s.setCharAt(0,'a');
        System.out.println(s);
        System.out.println(s.charAt(2));
        System.out.println(s.length());
        System.out.println(s.capacity());
        s.ensureCapacity(2);
        System.out.println(s);
        s.setLength(10);
        System.out.println(s);
        System.out.println(s.substring(2));
        System.out.println(s.indexOf("a"));
        System.out.println(s.lastIndexOf("e"));
    }

}
