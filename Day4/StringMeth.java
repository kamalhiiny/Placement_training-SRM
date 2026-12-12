package Day4;
import java.util.*;
public class StringMeth {
    static void main(String[] args) {
        //String.join(delimiter,string)
        String s=String.join("-","red","blue","green");
        System.out.println(s);
        int number=123;
        //String.valueOf(value)
        String s1=String.valueOf(number);
        System.out.println(s1);
        String s2="Hi";
        System.out.println(s2.repeat(3));//s.repeat(no.of.timestobe repeated)
        char[] charArray = s2.toCharArray();//s.tocharArray()
        System.out.println(Arrays.toString(charArray));//splitting of sepaarting each character
        String s3=" ";
        System.out.println(s3.isBlank());//boolean value of a string is blank or not!
        System.out.println(s3.isEmpty());//boolean value of a string is empty or not!
        String s4="red,blue,green";;
        System.out.println(java.util.Arrays.toString(s4.split(",")));//s.split("delelimiter")-used for splitting of each word
        String s5="abc1234567890bhfd";
        System.out.println(s5.replaceAll("[0-9]",""));//replaceAll(regex,replacement)
        System.out.println(s4.replace("e","o"));//s.replace(target,replacement)
        String s6=" j av a ";
        System.out.println("STRIP: "+s6.strip());//removes the spaces of the string
        System.out.println("TRIM: "+s6.trim());
        System.out.println(s6.length());
        System.out.println(s6.charAt(2));
        System.out.println(s6.substring(2));
        System.out.println(s6.substring(2,4));
        System.out.println(s6.equals(s5));//only execution
        System.out.println(s6.equalsIgnoreCase(s5));
        System.out.println(s6.compareTo(s5));//boolean
        System.out.println(s6.contains("a"));//boolean value
        System.out.println(s6.indexOf("a"));
        System.out.println(s6.lastIndexOf('a'));
        System.out.println(s6.startsWith("a"));
        System.out.println(s6.endsWith("a"));
        System.out.println(s6.toUpperCase());
        System.out.println(s6.toLowerCase());

    }
}

