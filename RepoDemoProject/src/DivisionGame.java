import java.util.Scanner;

/** Checked exception for input the game cannot use (for example a decimal number). */
class InvalidInputException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidInputException(String message) {
        super(message);
    }
}

/**
 * Lab 12 - Question 2: a division game for kids.
 *  - reads two integers and shows the quotient (and remainder)
 *  - dividing by zero raises ArithmeticException, which is caught
 *  - the game only works with integers: a decimal (or any non-integer) input makes
 *    readInteger() THROW an InvalidInputException, declared with THROWS
 *  - finally always runs at the end of each round
 */
public class DivisionGame {

    /** Reads one integer; decimals and other text are rejected with InvalidInputException. */
    static int readInteger(Scanner scanner, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        String text = scanner.nextLine().trim();
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            if (text.matches("[-+]?\\d*\\.\\d+")) {
                throw new InvalidInputException("\"" + text + "\" is a decimal number. Input is invalid, please give an integer number.");
            }
            throw new InvalidInputException("\"" + text + "\" is not a number. Input is invalid, please give an integer number.");
        }
    }

    /** Integer division; Java throws ArithmeticException when the divisor is 0. */
    static int divide(int dividend, int divisor) throws ArithmeticException {
        return dividend / divisor;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("*** Welcome to the Division Game! ***");
        int round = 1;
        String again = "y";

        while (again.equalsIgnoreCase("y")) {
            System.out.println();
            System.out.println("--- Round " + round + " ---");
            try {
                int dividend = readInteger(scanner, "Enter the first number: ");
                int divisor = readInteger(scanner, "Enter the second number: ");
                int quotient = divide(dividend, divisor);
                int remainder = dividend % divisor;
                System.out.println("Well done! " + dividend + " / " + divisor + " = " + quotient
                        + (remainder != 0 ? " (remainder " + remainder + ")" : ""));
            } catch (ArithmeticException e) {
                System.out.println("Oops! You cannot divide by zero. [ArithmeticException: " + e.getMessage() + "]");
            } catch (InvalidInputException e) {
                System.out.println("Oops! " + e.getMessage() + " [InvalidInputException]");
            } finally {
                System.out.println("Round " + round + " finished.");
            }
            round++;
            System.out.print("Play again? (y/n): ");
            again = scanner.hasNextLine() ? scanner.nextLine().trim() : "n";
        }
        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
