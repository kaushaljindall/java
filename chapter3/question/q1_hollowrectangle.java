package chapter3.question;

public class q1_hollowrectangle {
    public static void main(String[] args) {
        int m = 6; 
        for ( int i = 1 ; i <= m ; i++){
            for(int j = 1 ; j <= m ; j++){
                if( i == 1 || j == 1 || i == m || j == m ){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
