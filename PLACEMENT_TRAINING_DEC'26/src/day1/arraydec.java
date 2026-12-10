package DAY1;
import java.util.Arrays;
public class arraydec {
    public static void main(String[] args) {
        int [] num={10,20,30,40,50};
        System.out.println(Arrays.toString(num));
        for (int i=0;i<num.length;i++)
        {
           System.out.print(num[i]+" ");
        }
        for(int i=num.length-1;i>=0;i--)
        {
            System.out.println();
            System.out.print(num[i]+" ");
        }


    }
}
