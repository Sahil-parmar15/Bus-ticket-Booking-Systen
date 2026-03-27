import java.util.*;
import java.time.*;

public class BusBookingSystem {

    private Scanner sc = new Scanner(System.in);

    private Bus[] buses = new Bus[2];
    private Ticket[] tickets = new Ticket[20];
    private Passenger[] passengers = new Passenger[10];

    private int findEmptyBusSlot() {
        for (int i = 0; i < buses.length; i++) {
            if (buses[i] == null) return i;
        }
        return -1;
    }

    private int findEmptyTicketSlot() {
        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i] == null) return i;
        }
        return -1;
    }

    private int findEmptyPassengerSlot() {
        for (int i = 0; i < passengers.length; i++) {
            if (passengers[i] == null) return i;
        }
        return -1;
    }

    private Bus getBusById(String id) {
        for (Bus b : buses) {
            if (b != null && b.getBusId().equalsIgnoreCase(id))
                return b;
        }
        return null;
    }

    private Ticket getTicketById(String id) {
        for (Ticket t : tickets) {
            if (t != null && t.getTicketId().equalsIgnoreCase(id))
                return t;
        }
        return null;
    }

    private Passenger getPassengerByName(String name) {
        for (Passenger p : passengers) {
            if (p != null && p.getName().equalsIgnoreCase(name))
                return p;
        }
        return null;
    }

    // ===============================================
    // MAIN RUN LOOP
    // ===============================================
    public void run() throws SeatNotAvailableException {
        while (true) {
            System.out.println("\n==== ONLINE BUS BOOKING ====");
            System.out.println("1. Admin Login");
            System.out.println("2. Passenger Menu");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            String ch = sc.nextLine();

            switch (ch) {
                case "1":
                    adminFlow();
                    break;
                case "2":
                    passengerFlow();
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ===============================================
    // ADMIN SECTION
    // ===============================================
    private void adminFlow() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        if (!Admin.login(u, p)) {
            System.out.println("Invalid login!");
            return;
        }

        while (true) {
            System.out.println("\n-- Admin Panel --");
            System.out.println("1. Add Bus");
            System.out.println("2. View Buses");
            System.out.println("3. Update Bus");
            System.out.println("4. Delete Bus");
            System.out.println("5. Logout");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addBus();
                    break;
                case "2":
                    viewBuses();
                    break;
                case "3":
                    updateBus();
                    break;
                case "4":
                    deleteBus();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid!");
            }
        }
    }


    private void addBus() {
        int slot = findEmptyBusSlot();
        if (slot == -1) {
            System.out.println("No space for new buses!");
            return;
        }

        System.out.print("Bus No: ");
        String busNo = sc.nextLine();

        System.out.print("Source: ");
        String src = sc.nextLine();

        System.out.print("Destination: ");
        String dest = sc.nextLine();

        System.out.print("Distance: ");
        int dist = Integer.parseInt(sc.nextLine());

        System.out.print("Seats: ");
        int seats = Integer.parseInt(sc.nextLine());

        System.out.print("Departure Time (HH:mm): ");
        LocalTime time = LocalTime.parse(sc.nextLine());

        System.out.println("Bus Type: 1.AC 2.Non-AC 3.Sleeper 4.Express");
        String type = sc.nextLine();

        Bus b = switch (type) {
            case "1" -> new ACBus(busNo, src, dest, dist, seats, time);
            case "2" -> new NonACBus(busNo, src, dest, dist, seats, time);
            case "3" -> new SleeperBus(busNo, src, dest, dist, seats, time);
            case "4" -> new ExpressBus(busNo, src, dest, dist, seats, time);
            default -> null;
        };

        if (b != null) {
            buses[slot] = b;
            System.out.println("Bus added successfully: " + b.getBusId());
        }
    }


    private void viewBuses() {
        boolean empty = true;

        for (Bus b : buses) {
            if (b != null) {
                System.out.println(b.info());
                empty = false;
            }
        }

        if (empty)
            System.out.println("No buses available.");
    }


    private void deleteBus() {
        System.out.print("Enter Bus ID to delete: ");
        String id = sc.nextLine();

        boolean hasTickets = false;

        for (Ticket t : tickets) {
            if (t != null && t.getBusId().equalsIgnoreCase(id)) {
                hasTickets = true;
                break;
            }
        }

        if (hasTickets) {
            System.out.println("Cannot delete — active tickets exist for this bus!");
            return;
        }

        for (int i = 0; i < buses.length; i++) {
            if (buses[i] != null && buses[i].getBusId().equals(id)) {
                buses[i] = null;
                System.out.println("Bus deleted!");
                return;
            }
        }

        System.out.println("Bus not found!");
    }


    private void updateBus() {
        System.out.print("Enter Bus ID: ");
        String id = sc.nextLine();

        Bus b = getBusById(id);
        if (b == null) {
            System.out.println("Bus not found!");
            return;
        }

        System.out.println("1. Route\n2. Seats\n3. Departure Time");
        String opt = sc.nextLine();

        switch (opt) {
            case "1":
                System.out.print("New Source: ");
                String s = sc.nextLine();
                System.out.print("New Destination: ");
                String d = sc.nextLine();
                b.setRoute(s, d);
                System.out.println("Updated!");
                break;

            case "2":
                System.out.print("New Total Seats: ");
                int n = Integer.parseInt(sc.nextLine());
                b.setSeats(n);
                System.out.println("Updated!");
                break;

            case "3":
                System.out.print("New Time (HH:mm): ");
                b.setDepartureTime(LocalTime.parse(sc.nextLine()));
                System.out.println("Updated!");
                break;

            default:
                System.out.println("Invalid option!");
        }
    }

    // ===============================================
    // PASSENGER SECTION
    // ===============================================
    private void passengerFlow() throws SeatNotAvailableException {
        while (true) {
            System.out.println("\n-- Passenger Menu --");
            System.out.println("1. View Buses");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Ticket");
            System.out.println("5. Back");
            System.out.print("Choice: ");
            String c = sc.nextLine();

            switch (c) {
                case "1":
                    viewBuses();
                    break;
                case "2":
                    bookTicket();
                    break;
                case "3":
                    viewMyTickets();
                    break;
                case "4":
                    cancelTicket();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid!");
            }
        }
    }


    private void bookTicket() throws SeatNotAvailableException {
        System.out.print("Enter Bus ID: ");
        Bus bus = getBusById(sc.nextLine());

        if (bus == null) {
            System.out.println("Bus not found!");
            return;
        }

        System.out.print("Enter No. of Tickets (max 6): ");
        int num = Integer.parseInt(sc.nextLine());

        if (num > 6) {
            System.out.println("Max 6 allowed!");
            return;
        }

        if (num > bus.availableSeatsCount()) {
            System.out.println("Not enough seats!");
            return;
        }

        double totalFare = bus.calculateFare(num);

        Passenger[] tempPassengers = new Passenger[num];
        Ticket[] tempTickets = new Ticket[num];

        for (int i = 0; i < num; i++) {

            int ps = findEmptyPassengerSlot();
            int ts = findEmptyTicketSlot();

            if (ps == -1 || ts == -1) {
                System.out.println("Passenger/Ticket space full!");
                return;
            }

            System.out.println("\nPassenger " + (i + 1));
            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Gender: ");
            String gender = sc.nextLine();
            System.out.print("Age: ");
            int age = Integer.parseInt(sc.nextLine());
            System.out.print("Contact: ");
            String contact = sc.nextLine();

            Passenger p = new Passenger(name, gender, age, contact);
            passengers[ps] = p;

            System.out.print("Choose Seat: ");
            int seat = Integer.parseInt(sc.nextLine());

            if (!bus.isSeatAvailable(seat)) {
                System.out.println("Seat not free!");
                i--;
                continue;
            }

            bus.bookSeat(seat);

            Ticket t = new Ticket(name, bus.getBusId(), seat, bus.calculateFare(1));
            tickets[ts] = t;
            p.addTicket(t);

            tempPassengers[i] = p;
            tempTickets[i] = t;
        }

        Payment pay = new Payment(sc);
        if (!pay.makePayment(totalFare)) {
            System.out.println("Payment failed!");
            return;
        }

        System.out.println("\n=== BOOKING SUMMARY ===");
        for (Ticket t : tempTickets) {
            System.out.println(t);
        }
        System.out.println("Total Fare: ₹" + totalFare);
        System.out.println("=======================\n");

        System.out.print("Press Enter to continue...");
        sc.nextLine();
    }

    private void viewMyTickets() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        Passenger p = getPassengerByName(name);
        if (p == null) {
            System.out.println("Passenger not found!");
            return;
        }

        for (Ticket t : p.getTickets()) {
            System.out.println(t);
        }

        System.out.print("Press Enter to continue...");
        sc.nextLine();
    }


    private void cancelTicket() {
        System.out.print("Enter Ticket ID: ");
        Ticket t = getTicketById(sc.nextLine());

        if (t == null) {
            System.out.println("Ticket not found!");
            return;
        }

        Bus b = getBusById(t.getBusId());

        try {
            b.releaseSeat(t.getSeatNo());
        } catch (Exception e) {
            System.out.println("Seat release failed!");
        }

        // delete ticket
        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i] == t) {
                tickets[i] = null;
                break;
            }
        }

        System.out.println("Ticket cancelled successfully!");

        System.out.print("Press Enter to continue...");
        sc.nextLine();
    }

    // ===============================================
    public static void main(String[] args) throws SeatNotAvailableException {
        BusBookingSystem app = new BusBookingSystem();
        app.run();
    }
}
