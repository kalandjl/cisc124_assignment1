import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.print("Enter the first number \n or '0' to quit : ");
            int x = scanner.nextInt();

            if (x == 0) {
                break;
            } else {

                System.out.print("Enter operation : ");
                scanner.nextLine(); // clear new line
                String oper = scanner.nextLine();

                if (oper.equals("+") || oper.equals("-")
                || oper.equals("*") || oper.equals("/")
                || oper.equals("e")) {
                    System.out.print("Enter the second number : ");
                    int y = scanner.nextInt();
                    
                    if (oper.equals("+")) {
                        System.out.println(x + y);
                    } else if (oper.equals("-")) {
                        System.out.println(x - y);
                    } else if (oper.equals("*")) {
                        System.out.println(x * y);
                    } else if (oper.equals("/")) {
                        System.out.println(x / y);
                    } else if (oper.equals("e")) {
                        if (y >= 0) { // We already know y is an integer from the .nextInt() function
                            
                            int exp = 1;
                            
                            for (int i = 0; i < y; i++) {
                                exp = exp * x;
                            }

                            System.out.println(exp);
                        } else {
                            System.out.println("Error: illegal exponent");
                        }
                    }
                } else if (oper.equals("s")) {
                    
                    if (x > 0) {
                        System.out.println(x * x);
                    } else {
                        System.out.println("Error: negative square root");
                    }

                } else {
                    System.out.println("Unknown operation");
                }
            }

        }

    }
}