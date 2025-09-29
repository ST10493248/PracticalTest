import java.sql.SQLOutput;

//sub class
public class CricketRunsScored extends Cricket{

    //Constructors
    public CricketRunsScored(String batsmanName,String Stadium,int runs){
        super(batsmanName,Stadium,runs);
    }
    public void printReport(){
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("****************************************");
        System.out.println("CRICKET PLAYER :" + getBatsmanName());
        System.out.println("STADIUM :" + "  " +getStadium());
        System.out.println("TOTAL RUNS SCORED :" + "  " + getRuns());;
    }
}
