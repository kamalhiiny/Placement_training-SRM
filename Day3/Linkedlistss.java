package Day3;
import java.util.*;
public class Linkedlistss {
    static void main(String[] args) {
        LinkedList<Integer>a = new LinkedList<>();
        a.add(20);
        a.add(30);
        System.out.println(a.add(40));
        a.add(3,50);
        System.out.println(a);
        System.out.println(a.get(3));
        System.out.println(a.set(2,60));
        System.out.println(a.getFirst());
        System.out.println(a.getLast());
        System.out.println(a);
        System.out.println(a.removeFirst());
        System.out.println(a);
        System.out.println(a.removeLast());
        System.out.println(a);
        a.addFirst(10);
        a.addLast(70);
        System.out.println(a);
        a.add(20);
        System.out.println(a);
        System.out.println(a);

    }
}
