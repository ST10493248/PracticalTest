import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);// Batsmen and stadiums
        String[] batsmen = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};

        // 2D array: runs[stadium][batsman]
        int[][] runs = new int[3][3];

        System.out.println("SA CRICKETER APPLICATION\n");

        // Input runs for each batsman at each stadium
        for (int i = 0; i < stadiums.length; i++) {
            for (int j = 0; j < batsmen.length; j++) {
                System.out.print("Enter the number runs scored by " + batsmen[j] +
                        " at " + stadiums[i] + ": ");
                runs[i][j] = scanner.nextInt();
            }
        }
        System.out.println("\nRUNS SCORED REPORT");
        System.out.println("---------------------------------");

        for (int j = 0; j < batsmen.length; j++) {
            for (int i = 0; i < stadiums.length; i++) {
                System.out.println(batsmen[j] + " runs scored at " +
                        stadiums[i] + ": " + runs[i][j]);
            }
            System.out.println();
        }
        // Calculate total runs per stadium
        System.out.println("TOTAL RUNS AT STADIUMS");
        int[] totalPerStadium = new int[stadiums.length];
        int maxRuns = 0;
        String maxStadium = "";

        for (int i = 0; i < stadiums.length; i++) {
            int total = 0;
            for (int j = 0; j < batsmen.length; j++) {
                total += runs[i][j];
            }
            totalPerStadium[i] = total;
            System.out.println(stadiums[i].toUpperCase() + " = " + total);

            if (total > maxRuns) {
                maxRuns = total;
                maxStadium = stadiums[i];
            }
        }
        System.out.println("\nSTADIUM WITH THE MOST RUNS: " + maxStadium.toUpperCase());
    }
}