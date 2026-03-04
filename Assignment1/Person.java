package Assignment1;

public class Person {
    // Private variables (data hiding)
        private String name;
        private int age;

        // Setter method for name
        public void setName(String name) {
            this.name = name;
        }

        // Getter method for name
        public String getName() {
            return name;
        }

        // Setter method for age
        public void setAge(int age) {
            if (age > 0) {   // Validation
                this.age = age;
            } else {
                System.out.println("Invalid age!");
            }
        }

        // Getter method for age
        public int getAge() {
            return age;
        }

        public static void main(String[] args) {

            Person p1 = new Person();

            // Setting values using setter methods
            p1.setName("Aishwarya");
            p1.setAge(20);

            // Getting values using getter methods
            System.out.println("Name: " + p1.getName());
            System.out.println("Age: " + p1.getAge());
        }
    }

