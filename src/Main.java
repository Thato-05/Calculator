import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double num1;
        double num2;
        double result;
        int option;

        System.out.println("==Welcome==");
        System.out.println("A Simple Calculator Built To Help");

        do {
            System.out.println("\n===Menu===");
            System.out.println("\nChoose The Operation You Want to Perform\n");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            option = input.nextInt();

            switch (option) {
                case 1:
                    System.out.println("\nPerform Your Addition Here");
                    System.out.print("Enter The First Number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter The Second Number: ");
                    num2 = input.nextDouble();
                    result = num1 + num2;
                    System.out.println("Answer: " + result);
                    break;

                case 2:
                    System.out.println("\nPerform Your Subtraction Here");
                    System.out.print("Enter The First Number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter The Second Number: ");
                    num2 = input.nextDouble();
                    result = num1 - num2;
                    System.out.println("Answer: " + result);
                    break;

                case 3:
                    System.out.println("\nPerform Your Multiplication Here");
                    System.out.print("Enter The First Number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter The Second Number: ");
                    num2 = input.nextDouble();
                    result = num1 * num2;
                    System.out.println("Answer: " + result);
                    break;

                case 4:
                    System.out.println("\nPerform Your Division Here");
                    System.out.print("Enter The First Number: ");
                    num1 = input.nextDouble();
                    System.out.print("Enter The Second Number: ");
                    num2 = input.nextDouble();
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Answer: " + result);
                    } else {
                        System.out.println("Cannot Divide By Zero(0)");
                    }
                    break;

                case 5:
                    System.out.println("Thank You For Using Our Calculator");
                    break;

                default:
                    System.out.println("Invalid option. Please choose between 1 and 5.");
            }
        } while (option != 5);

        input.close();
    }
}
