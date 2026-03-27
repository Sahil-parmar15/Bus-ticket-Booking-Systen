import java.time.*;

class ACBus extends Bus {
    private static final double RATE_PER_KM = 3.0;

    public ACBus(String busNo, String src, String dest, int dist, int seats, LocalTime time) {
        super(busNo, src, dest, dist, seats, time, "AC");
    }

    public double calculateFare(int s) {
        return s * distanceKm * RATE_PER_KM;
    }
}
