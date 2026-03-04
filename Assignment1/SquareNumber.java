package Assignment1;

public class SquareNumber {
    // Method to calculate square
        public static int square(int num) {
            return num * num;
        }

        public static void main(String[] args) {
            int number = 5;
            int result = square(number);
            System.out.println("Square of " + number + " is: " + result);
        }
    }

