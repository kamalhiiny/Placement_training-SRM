package DAY1;

import java.util.Arrays;

public class sumofarr {
    public static void main(String[] args) {
        int[] num = {10, 20, 30, 40, 50};
        int sum=0;
        System.out.println(Arrays.toString(num));
        for (int i = 0; i < num.length; i++) {
           sum=num[i]+sum;
        }
        System.out.println("Summation is: "+sum);
    }
}
