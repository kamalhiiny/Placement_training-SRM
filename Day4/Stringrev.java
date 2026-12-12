package Day4;
import java.util.*;
public class Stringrev {
    static void main(String[] args) {
        String s="hello";
        String result="";
        for(int i=s.length()-1;i>=0;i--)
        {
            result+=s.charAt(i);
        }
        System.out.println(result);
    }
}
