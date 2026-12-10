package DAY1;

public class posnegzer {
    public static void main(String[] args) {
        int [] arr={1,2,3,4,5,6,-1,0};
        int zero=0;
        int pos=0;
        int neg=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]==0)
            {
                zero++;
            }
            else if(arr[i]>0)
            {
                pos++;
            }
            else {
                neg++;
            }
        }
        System.out.println(" Positive: "+pos+" Negative: "+neg+" Zeroes "+zero);

    }
}
