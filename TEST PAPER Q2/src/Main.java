import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);


        System.out.println("The cricketer name: ");
        String batsman = sc.nextLine();

        System.out.println("Enter the stadium: ");
        String stadium = sc.nextLine();

        System.out.println("Enter the total runs scored by Jacques Kallis at Wanderers: ");
        int runsScored = sc.nextInt();

        CricketRunsScored scored = new CricketRunsScored(batsman,stadium,runsScored);
        scored.printReport();

    }
}