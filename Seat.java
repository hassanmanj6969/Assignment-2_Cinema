enum SeatType {
    REGULAR(10),
    PREMIUM(15),
    VIP(20);

    private double price;

    SeatType(double price){
        this.price = price;
    }

    public double getPrice(){
        return price;
    }
}

public class Seat {

    private String row;
    private String seatID;
    private SeatType type;
    private boolean booked;

    public Seat(String row, int number, SeatType type){
        this.row = row;
        this.type = type;
        this.seatID = row + number; // reset per row
        this.booked = false;
    }

    public String getSeatID(){
        return seatID;
    }

    public SeatType getType(){
        return type;
    }

    public boolean isBooked(){
        return booked;
    }

    public void bookSeat(){
        booked = true;
    }

    public String toString(){
        return String.format("SeatID:%s Type:%s Price:%.2f Booked:%b",
                seatID, type, type.getPrice(), booked);
    }
}