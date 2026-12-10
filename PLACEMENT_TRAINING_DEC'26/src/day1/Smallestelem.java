package DAY1;

import java.util.Arrays;

public class Smallestelem {
    public static void main(String[] args) {
        int[] num = {10, 20, 30, 40, 50};
        System.out.println(Arrays.toString(num));
        int Smallest=num[0];
        for (int i = 0; i < num.length; i++) {
            if(Smallest>num[i])
            {
                Smallest=num[i];

            }
        }
        System.out.println("Largest: "+Smallest);
    }
}
