import java.util.Scanner;

public class MovieRating {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt user for the rating score
        System.out.print("Enter the movie rating (out of 5): ");
        double rating = scanner.nextDouble();

        // Judge the rating and display the result
        if (rating >= 4.5 && rating <= 5.0) {
            System.out.println("Rating: Must Watch / Blockbuster");
        } else if (rating >= 3.5 && rating < 4.5) {
            System.out.println("Rating: Great / Hit");
        } else if (rating >= 2.5 && rating < 3.5) {
            System.out.println("Rating: Average");
        } else if (rating >= 1.0 && rating < 2.5) {
            System.out.println("Rating: Below Average / Flop");
        } else if (rating >= 0 && rating < 1.0) {
            System.out.println("Rating: Poor");
        } else {
            System.out.println("Invalid rating! Please enter a value between 0 and 5.");
        }

        scanner.close();
    }
}
