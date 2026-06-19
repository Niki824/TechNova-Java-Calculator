import java.util.Scanner;

public class Calculator {
    public static void main(String [] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Java Calculator");

        System.out.println("Enter first number:");
        double num1 = input.nextDouble();

        System.out.println("Enter second number:");
        double num2 = input.nextDouble();

        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.println("Enter your choice:");
        int choice = input.nextInt();

        double result = 0;

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("Results = " + result);
                break;
            
            case 2:
                result = num1 - num2;
                System.out.println("Results = " + result);
                break;

            case 3:
                result = num1 * num2;
                System.out.println("Results = " + result);
                break;

            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Results = " + result);
                } else {
                    System.out.println("Cannot divide by 0");
                }
                break;

                default:
                    System.out.println("Invalid choice.....");
                }
                input.close();

        }
    }
