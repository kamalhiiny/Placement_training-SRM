package DAY1;

import java.util.Arrays;

public class Largestelem {
    public static void main(String[] args) {
        int[] num = {10, 20, 30, 40, 50};
        System.out.println(Arrays.toString(num));
        int largest=num[0];
        for (int i = 0; i < num.length; i++) {
            if(largest<num[i])
            {
                largest=num[i];

            }
        }
        System.out.println("Largest: "+largest);
    }
}
