public class Cricket {
    private String batsmanName;
    private String Stadium;
    private int runs;

    //Constructor
    public Cricket(String batsmanName, String Stadium,int runs){
        this.batsmanName = batsmanName;
        this.Stadium = Stadium;
        this.runs = runs;
    }

    //Getters
    public String getBatsmanName() {
        return batsmanName;
    }

    public String getStadium() {
        return Stadium;
    }

    public int getRuns() {
        return runs;
    }
}
