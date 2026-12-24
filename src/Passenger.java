public class Passenger {
    // keeping fields simple
    int passengerId;
    String name;
    String flightNumber;
    String ticketClass;
    int boardingGroup;

    // Constructor that initializes a new Passenger object
    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }

    // Writes passegerInfo that what it includes.
    public void passengerInfo() {
        System.out.println("ID: " + passengerId +
                "  Name: " + name +
                "  Flight: " + flightNumber +
                "  Class: " + ticketClass +
                "   Group: " + boardingGroup);
    }
}
