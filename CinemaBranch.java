public class CinemaBranch {

    private String branchName;
    private String city;
    private String location;
    private Screen[] screens;

    public CinemaBranch(String branchName, String city, String location){
        this.branchName = branchName;
        this.city = city;
        this.location = location;

        Movie movie1 = new Movie("Avengers","Action",180,"6 PM");
        Movie movie2 = new Movie("Inception","Sci-Fi",150,"8 PM");

        screens = new Screen[2];

        screens[0] = new Screen("Screen1","IMAX",movie1,3,4,SeatType.VIP);
        screens[1] = new Screen("Screen2","2D",movie2,3,4,SeatType.PREMIUM);
    }

    public String getBranchName(){
        return branchName;
    }

    public Screen[] getScreens(){
        return screens;
    }

    public String toString(){
        return String.format("Branch:%s City:%s Location:%s",
                branchName, city, location);
    }
}