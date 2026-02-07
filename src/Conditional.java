public class Conditional {
    static void main(String[] args) {
        int releaseYear = 2006;
        boolean includedInSubscription = true;
        double filmRating = 8.1;
        String subscriptionType = "Plus";

        if (releaseYear >= 2022) {
            System.out.println("Latest release that customers are enjoying!");
        } else {
            System.out.println("A classic worth the watch!");
        }

        if (includedInSubscription == true || subscriptionType.equals("Plus")) {
            System.out.println("Start watching");
        } else {
            System.out.println("Rent for 72 hours");
        }
    }
}