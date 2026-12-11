package Day3;
import java.util.*;
public class ArrayListss {
    static void main(String[] args) {
        ArrayList<Integer> a= new ArrayList<>();
        a.add(10);
        a.add(20);
        System.out.println(a.add(30));// variable.add()
        a.add(3,40);//add(index)
        System.out.println("After adding elem: "+a);
        System.out.println("Get value at 0th index: "+a.get(0));//get(index)
        System.out.println(a.set(1,99));//set(index,value)
        System.out.println("After Setting 99 at1st index: "+a);
        System.out.println("Removal of element in 3rd index: "+a.remove(3));//remove(index)
        System.out.println("Removal of integer 10: "+a.remove(Integer.valueOf(10)));
        System.out.println("Check whether array contains 10: "+a.contains(10));//contains()
        System.out.println("Returns the last index: "+a.lastIndexOf(a));
        System.out.println("Updated Array:"+ a);
        a.retainAll(Arrays.asList(20,30));//retain value
        System.out.println("Updated after RetainAll: "+a);
        System.out.println("Checks Whether array is empty"+a.isEmpty());//boolean answer
        ArrayList<Integer> b= new ArrayList<>();
        b.add(50);
        b.add(60);
        System.out.println("Operation of a and b ArrayList: "+a.addAll(b));//boolean answer(true if operation succes, false if failed)
        System.out.println("Addition of a and b ArrayList:"+a);
        System.out.println("Returns Index of 30: "+a.indexOf(30));//a.indexOf(Value)
        System.out.println("Updated Array:"+a);
        a.clear();//returns a empty array
        a.removeAll(Arrays.asList(a));// removes all the elements removes the array itself
        System.out.println(a);

    }
}
