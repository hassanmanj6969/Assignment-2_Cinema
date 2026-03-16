public class Screen {

    private String screenID;
    private String screenType;
    private Movie movie;
    private Seat[][] seats;

    public Screen(String screenID, String screenType, Movie movie, int rows, int cols, SeatType defaultType){
        this.screenID = screenID;
        this.screenType = screenType;
        this.movie = movie;

        seats = new Seat[rows][cols];

        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                seats[i][j] = new Seat(String.valueOf((char)('A'+i)), j+1, defaultType);
            }
        }
    }

    public String getScreenID(){
        return screenID;
    }

    public Seat[][] getSeats(){
        return seats;
    }

    public void displaySeats(){
        for(int i = 0; i < seats.length; i++){
            for(int j = 0; j < seats[i].length; j++){
                System.out.print(seats[i][j] + " | ");
            }
            System.out.println();
        }
    }

    public void bookSeat(String seatID){
        for(int i = 0; i < seats.length; i++){
            for(int j = 0; j < seats[i].length; j++){
                if(seats[i][j].getSeatID().equals(seatID)){
                    if(!seats[i][j].isBooked()){
                        seats[i][j].bookSeat();
                        System.out.println("Seat " + seatID + " booked");
                        return;
                    } else {
                        System.out.println("Seat already booked");
                        return;
                    }
                }
            }
        }
        System.out.println("Seat not found");
    }

    public String toString(){
        return String.format("Screen:%s Type:%s Movie:%s",
                screenID, screenType, movie);
    }
}