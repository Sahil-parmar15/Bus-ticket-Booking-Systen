import java.time.*;

class ExpressBus extends Bus {
    private static final double RATE_PER_KM = 2.0;

    public ExpressBus(String busNo, String src, String dest, int dist, int seats, LocalTime time) {
        super(busNo, src, dest, dist, seats, time, "Express");
    }

    public double calculateFare(int s) {
        return s * distanceKm * RATE_PER_KM;
    }
}
