package Assignment1;

public class Student2 {
    String name;
        int marks;

        // Constructor
        Student2(String n, int m) {
            name = n;
            marks = m;
        }

        void display() {
            System.out.println("Student Name: " + name);
            System.out.println("Marks: " + marks);
        }

        public static void main(String[] args) {

            // Creating objects using constructor
            Student2 s1 = new Student2("Aishwarya", 90);
            Student2 s2 = new Student2("Ravi", 85);

            s1.display();
            System.out.println();
            s2.display();
        }
    }

