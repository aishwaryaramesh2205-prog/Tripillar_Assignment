package Assignment1;
import java.util.Scanner;
public class SwapWithThirdVariable {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            System.out.println("Before Swapping: a = " + a + ", b = " + b);

            int temp = a;   // Store a in temp
            a = b;          // Assign b to a
            b = temp;       // Assign temp to b

            System.out.println("After Swapping: a = " + a + ", b = " + b);

            sc.close();
        }
    }

