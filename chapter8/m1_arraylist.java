package chapter8;
import java.util.*;

public class m1_arraylist {
    public static void main(String[] args) {
       ArrayList <Integer> list = new ArrayList<>();

       //add elements 
       list.add(0);
       list.add(2);
       list.add(4);
       list.add(5);

       System.out.println(list);
                        
        //.get 

        int ele = list.get(0);
        System.out.println(ele);


        // add element at some idx
        list.add(1,3);
        System.out.println(list);

        // set element
        list.set(0, 5);
        System.out.println(list);

        int si = list.size();
        System.out.println(si);

        Collections.sort(list);
        System.out.println(list);

    }
}
