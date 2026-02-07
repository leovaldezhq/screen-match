import java.util.Scanner;

public class Reader {
    static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.println("Type in your favourite movie");
        String movie = reader.nextLine();
        System.out.println("What is the movie's release year?");
        int releaseYear = reader.nextInt();
        System.out.println("On a scale of 1-10, rate the movie");
        double rate = reader.nextDouble();

        System.out.println(movie);
        System.out.println(releaseYear);
        System.out.println(rate);
    }
}
