import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        double num1, num2, result;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the first number:");
        // Check if the input is a valid double
        if (sc.hasNextDouble()) {
            num1 = sc.nextDouble();
        } else {
            System.out.println("Invalid input for the first number. Please enter a number.");
            sc.close();
            return;
        }

        System.out.println("Enter the operator (+, -, *, /):");
        char operator = sc.next().charAt(0);

        System.out.println("Enter the second number:");
        // Check if the input is a valid double
        if (sc.hasNextDouble()) {
            num2 = sc.nextDouble();
        } else {
            System.out.println("Invalid input for the second number. Please enter a number.");
            sc.close();
            return;
        }

        result = 0; // Initialize result

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed.");
                    sc.close();
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("Error: Invalid operator entered.");
                sc.close();
                return;
        }

        System.out.println("The final result: " + num1 + " " + operator + " " + num2 + " = " + result);
        sc.close(); // Close the scanner
    }
}
