// CustomExceptions.java
class BusNotFoundException extends Exception {
    public BusNotFoundException(String msg) { super(msg); }
}

class SeatNotAvailableException extends Exception {
    public SeatNotAvailableException(String msg) { super(msg); }
}

class InsufficientSeatsException extends Exception {
    public InsufficientSeatsException(String msg) { super(msg); }
}

class TicketLimitExceededException extends Exception {
    public TicketLimitExceededException(String msg) { super(msg); }
}
