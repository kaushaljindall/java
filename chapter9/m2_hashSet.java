package chapter9;
import java.util.*;

public class m2_hashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
         set.add(10);
        set.add(20);
        set.add(30);
        set.add(10);
        for(int value : set){
            System.out.println(value);
        }
    }
}
