package chapter2.question;
import java.util.*;

public class q1_absoluteValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        if(n < 0){
            n = n* -1;
        }

        System.out.println(n);

        sc.close();
    }
}
