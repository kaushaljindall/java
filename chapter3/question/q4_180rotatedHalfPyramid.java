package chapter3.question;

public class q4_180rotatedHalfPyramid {
    public static void main(String[] args) {

        for (int i = 3; i >= 1; i--) {

            // Spaces
            for (int j = 1; j <= i; j++) {
                System.out.print("  ");
            }

            // Stars
            for (int j = 4 - i; j <= 4; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}