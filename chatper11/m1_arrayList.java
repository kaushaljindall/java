package chatper11;
import java.util.*;


public class m1_arrayList {
     public static void main(String[] args) {
        List<Integer> a= new ArrayList<>();

        a.add(10);
        a.add(30);
        a.add(79);
        System.out.println(a);
        System.out.println(a.size());
        System.out.println(a.contains(79));        
    }
}


// .add()
// .get(idx)
// .size()
// .add(idx , ele)
// set(idx , newVal)
// .remove (idx)
// .remove (Integer.valueOf(ele))
// .contains(Integer.valueof(ele))