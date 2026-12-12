package Day4;
import java.util.*;
public class ascii_val {
    static void main(String[] args) {
        for(int i=0;i<26;i++)
        {
            System.out.print((char)(i+65)+" ");
        }
        System.out.println();
        for(char ch='A';ch<='Z';ch++)
        {
            System.out.print(ch+" ");
        }
        //all 2 digit palindrome
        for(int i=1;i<=9;i++)
        {
            for(int j=0;j<=9;j++)
            {
                System.out.println(i+" "+j+" "+i);
            }
        }
    }
}
