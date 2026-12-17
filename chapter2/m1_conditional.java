package chapter2;
import java.util.Scanner;
public class m1_conditional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nn = sc.nextInt();
        if(nn % 2 ==0){
            System.out.println(nn + " is even");
        }
        else{
            System.out.println(nn + " is odd");

        }

        sc.close();
    }
}
