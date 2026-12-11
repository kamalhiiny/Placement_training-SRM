package Day3;
import java.util.*;
import java.util.HashSet;
public class HashSetss {
    static void main(String[] args) {
        HashSet<Integer> a= new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);
        HashSet<Integer> b= new HashSet<>();
        b.add(15);
        b.add(2);
        b.add(30);
        a.add(null);
        b.add(null);
        System.out.println(a.addAll(b));
        System.out.println(a);

        System.out.println(new HashSet<>());//Annoymous object
    }
}
