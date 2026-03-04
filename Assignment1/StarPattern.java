package Assignment1;

public class StarPattern {

        public static void main(String[] args) {

            int rows = 5;  // Number of rows

            for (int i = 1; i <= rows; i++) {   // Outer loop for rows

                for (int j = 1; j <= i; j++) {  // Inner loop for printing stars
                    System.out.print("*");
                }

                System.out.println();  // Move to next line
            }
        }
    }

