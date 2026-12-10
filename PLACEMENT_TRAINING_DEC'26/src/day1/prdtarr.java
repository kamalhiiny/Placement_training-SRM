package DAY1;

import java.util.Arrays;

public class prdtarr {
    public static void main(String[] args) {
        int [] arr={2,4,5,3};
        int pr=1;
        for(int i=0;i<arr.length;i++)
        {
            pr=arr[i]*pr;
        }
        System.out.println(pr);
    }
}
