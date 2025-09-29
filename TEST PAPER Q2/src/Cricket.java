public abstract class Cricket implements iCricket{

    protected String batsman;
    protected String stadium;
    protected int runsScored;


    // constructor with parameters
    public Cricket(String batsman, String stadium, int runsScored){
        this.batsman = batsman;
        this.stadium = stadium;
        this.runsScored = runsScored;
    }

    // methods
    @Override
    public String getBatsman(){
        return  batsman;
    }

    @Override
    public String getStadium(){
        return stadium;
    }

    @Override
    public int getRunsScored(){
        return runsScored;
    }
}
