import java.util.Scanner;

public class SecondLoop {
    static void main(String[] args) {
        Scanner reader =  new Scanner(System.in);
        double averageRating = 0;
        double rating = 0;
        int totalRatings = 0;

        while (rating != -1) {
            System.out.println("Enter your rating for the movie or type -1 to stop");
            rating = reader.nextDouble();

            if (rating != -1) {
                averageRating += rating;
                totalRatings++;
            }
        }

        System.out.println("The average rating is " + averageRating/totalRatings);
    }
}