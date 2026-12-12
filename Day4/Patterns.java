package Day4;
import java.util.*;
public class Patterns {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no of line: ");
        int n=sc.nextInt();
        System.out.print("enter the String: ");
        String s=sc.next();
        char[] arr=s.toCharArray();
        int num=1;
        //Pattern0
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++)
            {
                System.out.print(num++);
            }
            System.out.println();
        }
        System.out.println();
        //Pattern1
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n;j++)
            {
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern2
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=n;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();
        //pattern3
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=n;j++)
            {
                System.out.print((char)(i+65)+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern4
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=n;j++)
            {
                System.out.print((char)(j+65)+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern5
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=n;j++)
            {
                System.out.print((char)(i+97)+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern6
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<=n;j++)
            {
                System.out.print((char)(j+97)+" ");
            }
            System.out.println();
        }
        System.out.println();


        //Pattern7
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length;j++)
            {
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern 8
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length;j++)
            {
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern9
        for(int i=arr.length-1;i>=0;i--)
        {
            for(int j=arr.length-1;j>=0;j--)
            {
                System.out.print(arr[j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        //Pattern 10
        for(int i=arr.length-1;i>=0;i--)
        {
            for(int j=arr.length-1;j>=0;j--)
            {
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        System.out.println();
        //pattern 11
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++)
            {
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println();
        //pattern12
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();
        //pattern13
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++)
            {
                System.out.print(i+" ");
            }
            System.out.println();
        }
        System.out.println();
        //pattern14
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++)
            {
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();


    }
}
