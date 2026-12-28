public class LeapYearCheck {
    public static void main(String[] args) {
        // Initialize an integer and assign 28 or 29
        int febDays = 29;

        // Use the ternary operator to determine the result
        String result = (febDays == 29) ? "Leap Year" : "Not a Leap Year";

        // Display the output
        System.out.println(result);
    }
}

