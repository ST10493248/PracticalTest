import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Scanner allows you to input
        Scanner sc = new Scanner(System.in);
        System.out.println(" The Cricketer name :");
        String name = sc.nextLine();

        System.out.println("Enter the stadium: ");
        String stadium = sc.nextLine();

        System.out.println("Enter the total runs scored by : "+ "  " + name +"  "+ "at" + " " + stadium);
        int runs = sc.nextInt();

        //creating an object
        CricketRunsScored cs = new CricketRunsScored(name, stadium, runs);

        cs.printReport();
    }
}