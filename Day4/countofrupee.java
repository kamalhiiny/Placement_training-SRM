package Day4;
import java.util.*;
public class countofrupee {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the amount: ");
        int a=sc.nextInt();
        System.out.println("500 notes: "+a/500);a=a%500;
        System.out.println("200 notes: "+a/200);a=a%200;
        System.out.println("100 notes: "+a/100);a=a%100;
        System.out.println("50 notes: "+a/50);a=a%50;
        System.out.println("20 notes: "+a/20);a=a%20;
        System.out.println("10 notes: "+a/10);a=a%10;
        System.out.println("2 notes: "+a/2);a=a%2;
        System.out.println("1 notes: "+a/1);a=a%1;

    }

}
