import java.time.*;

// Bus.java
abstract class Bus {
    private static int counter = 100;
    protected String busId;
    protected String busNo;
    protected String source;
    protected String destination;
    protected String busType;
    protected int totalSeats;
    protected boolean[] seats;
    protected LocalTime departureTime;
    protected int distanceKm;

    public Bus(String busNo, String source, String destination, int distanceKm, int totalSeats, LocalTime time,
            String busType) {
        this.busId = generateBusId();
        this.busNo = busNo;
        this.source = source;
        this.destination = destination;
        this.distanceKm = distanceKm;
        this.totalSeats = totalSeats;
        this.departureTime = time;
        this.busType = busType;
        this.seats = new boolean[totalSeats + 1];
    }

    private String generateBusId() {
        counter++;
        return "B" + counter;
    }

    public String getBusId() {
        return busId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public String getBusType() {
        return busType;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public int availableSeatsCount() {
        int c = 0;
        for (int i = 1; i <= totalSeats; i++)
            if (!seats[i])
                c++;
        return c;
    }

    public boolean isSeatAvailable(int n) {
        return n >= 1 && n <= totalSeats && !seats[n];
    }

    public void bookSeat(int n) throws SeatNotAvailableException {
        if (!isSeatAvailable(n))
            throw new SeatNotAvailableException("Seat " + n + " not available!");
        seats[n] = true;
    }

    public void releaseSeat(int n) throws SeatNotAvailableException {
        if (n < 1 || n > totalSeats || !seats[n])
            throw new SeatNotAvailableException("Seat " + n + " not booked!");
        seats[n] = false;
    }

    public String seatStatus() {
        StringBuilder s = new StringBuilder("[");
        for (int i = 1; i <= totalSeats; i++) {
            s.append(seats[i] ? (i + "B") : i);
            if (i < totalSeats)
                s.append(", ");
        }
        s.append("]");
        return s.toString();
    }

    public abstract double calculateFare(int seats);

    public String info() {
        return String.format("%s | %s (%s->%s) | Type:%s | Seats:%d | Availlable:%d | Time:%s",
                busId, busNo, source, destination, busType, totalSeats, availableSeatsCount(), departureTime);
    }

    public void setRoute(String source, String destination) {
        this.source = source;
        this.destination = destination;
    }

    public void setSeats(int totalSeats) {
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats + 1];
    }

    public void setDepartureTime(LocalTime time) {
        this.departureTime = time;
    }

}
