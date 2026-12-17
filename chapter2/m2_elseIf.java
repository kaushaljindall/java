package chapter2;
import java.util.*;

public class m2_elseIf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        if(age < 18){
            System.out.println("kid");
        }
        else if(age >=18 && age <50){
            System.out.println("adult");
        }
        else{
            System.out.println("do rest and take care");
        }
        sc.close();
    }
}
