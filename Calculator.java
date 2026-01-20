// Name: Kalan Jarvis-Loewen
// Student Number: 25018721
// I confirm that this submission is my own work and is consistent with the Queen's regulations on Academic Integrity.

// Java Calculator Program
// This program takes a user input of either 1 or 2 numbers, a mathematic operation, and subsequently
// returns the correct mathematical operation. The program can handle addition, subtraction, multiplcation,
// division, exponents and square root logic.
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        // Initialize scanner object for CLI user input
        Scanner scanner = new Scanner(System.in);

        while (true) {

            // Initial number user input 'x'
            System.out.print("Enter the first number \n or '0' to quit : ");
            int x = scanner.nextInt();

            // 0 to exit program
            if (x == 0) {
                break;
            } else {

                // Prompt for operation 'oper'
                System.out.print("Enter operation : ");
                scanner.nextLine(); // clear new line
                String oper = scanner.nextLine();

                // If operation symbol input is valid and requires second number
                if (oper.equals("+") || oper.equals("-")
                || oper.equals("*") || oper.equals("/")
                || oper.equals("e")) {
                    System.out.print("Enter the second number : ");
                    int y = scanner.nextInt();
                    
                    if (oper.equals("+")) { // Addition
                        System.out.println(x + y);
                    } else if (oper.equals("-")) { // Subtraction
                        System.out.println(x - y);
                    } else if (oper.equals("*")) { // Multiplication
                        System.out.println(x * y);
                    } else if (oper.equals("/")) { // Division
                        System.out.println((double) x / y); // use double division instead of float division
                    } else if (oper.equals("e")) { // Exponent
                        if (y >= 0) { 
                            
                            int exp = 1;
                            
                            // For range(y) complete exponent arithmatic
                            for (int i = 0; i < y; i++) {
                                exp = exp * x;
                            }

                            System.out.println(exp);
                        } else { // Exponent must be positive
                            System.out.println("error: illegal exponent");
                        }
                    }
                } else if (oper.equals("s")) { // If operation is square root 's'
                    
                    if (x > 0) {
                        System.out.println(Math.sqrt(x));
                    } else { // Math.sqrt() must intake x greater or equal to 0
                        System.out.println("error: negative square root");
                    }

                } else { // Non valid operation user input
                    System.out.println("error: unknown operation");
                }
            }

        }
        
        // Close scanner object to prevent resource leak
        scanner.close();
    }
}