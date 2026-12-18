package chapter6;


public class m2_stringBuilder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Kaushal");

        System.out.println(sb.charAt(0));
        sb.setCharAt(0 , 'a');
        System.out.println(sb);

    }
}
