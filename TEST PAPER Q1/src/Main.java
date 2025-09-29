import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] batsman = {"Jacques Kallis", "Hashim Amla", "AB De Villiers"};
        String[] stadium = {"Kingsmead","ST Georges","Wanderers"};
        int[][] runsScored = new int[batsman.length][stadium.length];


        System.out.println("SA CRICKETER APPLICATION");
        System.out.println("*********************************************");

        for (int i = 0; i < batsman.length; i++) {
            for (int j = 0; j < stadium.length ; j++) {
                System.out.println("Enter the number runs scored by " + batsman[j] + " at " + stadium[i] + ": ");
                runsScored[i][j] = sc.nextInt();
            }
        }
        System.out.println("*********************************************");
        System.out.println("RUNS SCORED REPORT");
        System.out.println("*********************************************");

        for (int i = 0; i <batsman.length ; i++) {
            for (int j = 0; j < stadium.length ; j++) {
                System.out.println(batsman[i] + " runs scored at " + stadium[i] + ": " + runsScored[i][j]);
            }

        }
        System.out.println("*********************************************");
        System.out.println("TOTAL RUNS AT STADIUM");
        System.out.println("*********************************************");

        int total = 0;

        if (total <runsScored.length)
            System.out.println(runsScored.length);

        for (int i = 0; i < stadium.length; i++) {
            for (int j = 0; j < runsScored.length; j++) {
                System.out.println(stadium[i] + "  " +runsScored[i][j]);

            }
        }
        System.out.println();

        System.out.println("STADIUM WITH THE MOST RUNS: " + stadium.length );
        System.out.println("*********************************************");
    }
}