import java.time.*;

class NonACBus extends Bus {
    private static final double RATE_PER_KM = 1.5;

    public NonACBus(String busNo, String src, String dest, int dist, int seats, LocalTime time) {
        super(busNo, src, dest, dist, seats, time, "Non-AC");
    }

    public double calculateFare(int s) {
        return s * distanceKm * RATE_PER_KM;
    }
}
