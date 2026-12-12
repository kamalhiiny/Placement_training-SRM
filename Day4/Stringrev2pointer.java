package Day4;

public class Stringrev2pointer {
    public static void main(String[] args) {
        String s = "Hello";
        char[] a = s.toCharArray();

        int left = 0;
        int right = a.length - 1;

        while (left < right) {
            // Swap characters at left and right
            char temp = a[left];
            a[left] = a[right];
            a[right] = temp;

            // Move pointers toward the center
            left++;
            right--;
        }

        String reversed = new String(a);
        System.out.println(reversed); // Output: olleH
    }
}
