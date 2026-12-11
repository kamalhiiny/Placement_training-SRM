package Day3;
import java.util.*;
public class Vectors {
    static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(20);
        a.add(2,30);
        a.get(2);
        a.set(1,15);
        a.remove(1);
        a.remove(Integer.valueOf(10));
        System.out.println(a.contains(20));
        System.out.println(a.indexOf(20));
        System.out.println(a.lastIndexOf(a));
        System.out.println(a.size());
        System.out.println(a.isEmpty());
        System.out.println(a);
        Vector<Integer> b = new Vector<>();
        b.add(40);
        b.add(30);
        a.addAll(b);
        a.retainAll(Arrays.asList(20,30));
        a.addElement(60);
        System.out.println(a.elementAt(1));
        System.out.println(a);

        a.clear();
        System.out.println(a);

    }
}
