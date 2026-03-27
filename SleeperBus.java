import java.time.*;

class SleeperBus extends Bus {
    private static final double RATE_PER_KM = 2.5;

    public SleeperBus(String busNo, String src, String dest, int dist, int seats, LocalTime time) {
        super(busNo, src, dest, dist, seats, time, "Sleeper");
    }

    public double calculateFare(int s) {
        return s * distanceKm * RATE_PER_KM;
    }
}
