import java.util.Scanner;

public class Loop {
    static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        double averageRating = 0;
        double rating = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Enter your rating for the movie: ");
            rating = reader.nextDouble();
            averageRating += rating;
        }

        System.out.println("The average rating is " + averageRating/3);
    }
}