package Assignment1;

public class Student {

        // Attributes
        String name;
        int marks;

        // Method to display details
        void display() {
            System.out.println("Student Name: " + name);
            System.out.println("Marks: " + marks);
        }

        public static void main(String[] args) {

            // Creating object of Student class
            Student s1 = new Student();

            // Assigning values
            s1.name = "Aishwarya";
            s1.marks = 85;

            // Displaying details
            s1.display();
        }
    }

