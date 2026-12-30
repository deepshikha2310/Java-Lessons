import java.util.Scanner;

public class RotateNumberWithLoops {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input the number and the rotation count
        System.out.print("Enter the number: ");
        int num = scanner.nextInt();

        System.out.print("Enter the rotate number: ");
        int k = scanner.nextInt();

        // Step 1: Count the total number of digits using a loop
        int temp = num;
        int digits = 0;
        while (temp > 0) {
            temp = temp / 10;
            digits++;
        }

        // Normalize k in case k is larger than the number of digits
        k = k % digits;

        // Step 2: Calculate 10^(digits - 1) using a loop to place the moved digit at the front
        int multiplier = 1;
        for (int i = 1; i < digits; i++) {
            multiplier = multiplier * 10;
        }

        // Step 3: Rotate the number one digit at a time, k times, using a loop
        for (int i = 1; i <= k; i++) {
            int lastDigit = num % 10;     // Extract the last digit (e.g., 8)
            int remaining = num / 10;     // Remove the last digit (e.g., 1234567)
            num = (lastDigit * multiplier) + remaining; // Put last digit in front (81234567)
        }

        System.out.println("Output: " + num);

        scanner.close();
    }
}
