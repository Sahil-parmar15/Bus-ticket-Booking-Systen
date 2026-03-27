import java.time.*;

class Ticket {
    private static int counter = 1000;
    private String ticketId, passengerName, busId;
    private int seatNo;
    private double fare;
    private LocalDate bookingDate;

    public Ticket(String passengerName, String busId, int seatNo, double fare) {
        this.ticketId = "T" + (++counter);
        this.passengerName = passengerName;
        this.busId = busId;
        this.seatNo = seatNo;
        this.fare = fare;
        this.bookingDate = LocalDate.now();
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getBusId() {
        return busId;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public double getFare() {
        return fare;
    }

    public String toString() {
        return String.format("TicketID:%s | Passenger:%s | Bus:%s | Seat:%d | Fare:₹%.2f | Date:%s",
                ticketId, passengerName, busId, seatNo, fare, bookingDate);
    }
}
