class Passenger {
    private String name, gender, contact;
    private int age;

    // Each passenger can have max 5 tickets
    private Ticket[] myTickets = new Ticket[5];

    public Passenger(String name, String gender, int age, String contact) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.contact = contact;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public String getContact() {
        return contact;
    }

    // --- Add Ticket Using Arrays ---
    public boolean addTicket(Ticket t) {
        for (int i = 0; i < myTickets.length; i++) {
            if (myTickets[i] == null) {
                myTickets[i] = t;
                return true;
            }
        }
        System.out.println("This passenger already has max tickets.");
        return false;
    }

    // --- Remove Ticket Using Arrays ---
    public boolean removeTicket(Ticket t) {
        for (int i = 0; i < myTickets.length; i++) {
            if (myTickets[i] == t) {
                myTickets[i] = null;
                return true;
            }
        }
        return false;
    }

    // --- Get All Tickets ---
    public Ticket[] getTickets() {
        return myTickets;
    }
}
