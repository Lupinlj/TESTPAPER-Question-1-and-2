public class CricketRunsScored extends Cricket {

    public CricketRunsScored(String batsman, String stadiumName, int runsScored){
        super(batsman, stadiumName, runsScored);
    }


    // print report
    public void printReport(){
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("****************************************");
        System.out.println("CRICKET PLAYER: " + batsman);
        System.out.println("STADIUM: " + stadium);
        System.out.println("TOTAL RUNS SCORED: " + runsScored);
    }

}
