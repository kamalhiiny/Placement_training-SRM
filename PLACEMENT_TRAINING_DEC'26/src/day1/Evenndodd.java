package DAY1;
import java.util.Arrays;
public class Evenndodd {
        public static void main(String[] args) {
            int[] num = {-1, -9, 0, -5, 2};
            System.out.println(Arrays.toString(num));
            int even=0;
            int odd=0;
            for (int i = 0; i < num.length; i++) {
                if(num[i]%2==0)
                {
                    even++;
                }
                else {
                    odd++;
                }
            }
            System.out.println("Count of Even Numbers: "+even);
            System.out.println("Count of Odd Numbers: "+odd);
        }

}
