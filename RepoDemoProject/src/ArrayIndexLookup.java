import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * Lab 12 - Question 1:
 *  - creates an array of 10 randomly chosen integers
 *  - asks the user for an index and shows the element stored there
 *  - an index outside 0..9 raises ArrayIndexOutOfBoundsException -> "Out of Bounds"
 */
public class ArrayIndexLookup {

    public static void main(String[] args) {
        int[] numbers = new int[10];
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(100) + 1;          // random value from 1 to 100
        }
        System.out.println("Array of 10 random integers: " + Arrays.toString(numbers));

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the index of the array (0-9): ");
        try {
            int index = scanner.nextInt();
            System.out.println("Element at index " + index + " = " + numbers[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Out of Bounds");
        } catch (InputMismatchException e) {
            System.out.println("Invalid input: the index must be a whole number.");
        } finally {
            scanner.close();
        }
    }
}
