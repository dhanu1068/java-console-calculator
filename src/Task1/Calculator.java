package Task1;
import java.util.Scanner;

public class Calculator {
        // Addition
        public static double add(double a, double b) {
            return a + b;
        }
        // Subtraction
        public static double subtract(double a, double b) {
            return a - b;
        }
        // Multiplication
        public static double multiply(double a, double b) {
            return a * b;
        }
        // Division
        public static double divide(double a, double b) {
            if (b == 0) {
                System.out.println("Cannot divide by zero.");
                return Double.NaN; // Not a Number
            }
            return a / b;
        }

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            boolean calculate = true;

            System.out.println(" Welcome to the Java Console Calculator!");

            while (calculate) {
                System.out.println("\nChoose operation:");
                System.out.println("1. Add");
                System.out.println("2. Subtract");
                System.out.println("3. Multiply");
                System.out.println("4. Divide");
                System.out.println("5. Exit");
                System.out.print("Enter your choice (1-5): ");
                int choice = scanner.nextInt();

                if (choice == 5) {
                    calculate = false;
                    System.out.println("Exiting calculator...");
                    break;
                }

                // Input numbers
                System.out.print("Enter first number: ");
                double num1 = scanner.nextDouble();
                System.out.print("Enter second number: ");
                double num2 = scanner.nextDouble();

                double result = 0;
                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        break;
                    case 4:
                        result = divide(num1, num2);
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1 to 5.");
                        continue;
                }

                System.out.println("Result: " + result);
            }

            scanner.close();
        }
    }


