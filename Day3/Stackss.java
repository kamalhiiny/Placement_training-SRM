package Day3;
import java.util.*;
public class Stackss {
    static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        a.push(30);
        System.out.println(a);
        System.out.println(a.peek());
        a.pop();
        System.out.println(a);
        System.out.println(a.search(10));
        System.out.println(a.size());
        System.out.println(a.isEmpty());
        System.out.println(a.contains(10));
        a.clear();
        a.empty();
        System.out.println("Emptied:"+a);
    }
}
