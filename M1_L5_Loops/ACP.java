import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for the number of terms
        System.out.print("Enter the number of terms (N): ");
        int n = scanner.nextInt();

        int first = 0, second = 1;

        System.out.print("Fibonacci Series: ");

        // Generate and print N terms
        for (int i = 1; i <= n; i++) {
            System.out.print(first + " ");

            // Calculate the next term by adding the previous two
            int next = first + second;
            first = second;
            second = next;
        }

        scanner.close();
    }
}
