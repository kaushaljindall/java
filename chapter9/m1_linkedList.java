package chapter9;
import java.util.*;

public class m1_linkedList {
    public static void main(String[] args) {
        LinkedList <String> list = new LinkedList<>();
        
        list.addFirst("a");
        list.addFirst("is");

        System.out.println(list);

        list.addLast("this");
        System.out.println(list);
        list.add(2,"idk");
        System.out.println(list);
    }
}
