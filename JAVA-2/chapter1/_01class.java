package chapter1;

class Student{
    String name; 
    int rollno;

    Student(String n ,int r){
        name = n;
        rollno = r;
    }
    void display(){
        System.out.println(name + " " + rollno);
    }
    int bestMatch(int a , int  b){
        return a+b;
    }
}
public class _01class {
    public static void main(String[] args) {
        Student s1 = new Student("kaushal" , 3119);
        // s1.name = "Kaushal";
        // s1.rollno = 3119;

        s1.display();
        System.out.println( s1.bestMatch(s1.rollno, 3120));
    }
}
