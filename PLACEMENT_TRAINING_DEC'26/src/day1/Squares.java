package DAY1;

import java.util.Arrays;

import static java.lang.Math.pow;

public class Squares {
   public static void main(String [] args) {
       int[] arr = {2, 5, 3, 8, 6, 9};
       for (int i = 0; i < arr.length; i++)
       {
            arr[i]=arr[i]*arr[i];
       }
       System.out.println(Arrays.toString(arr));
   }
}
