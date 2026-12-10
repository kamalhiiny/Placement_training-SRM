package DAY1;

public class Avgarray {
    public static void main(String[] args) {
        int []arr={1,2,3,4};
        float sum=0;
        float avg;
        int n=arr.length;
        for(int i=0;i<=n;i++)
        {
            sum=sum+i;

        }
        int b= n-1;
        avg=sum%b;
        System.out.println("Sum: "+sum+ "Avg: "+avg);

    }
}
