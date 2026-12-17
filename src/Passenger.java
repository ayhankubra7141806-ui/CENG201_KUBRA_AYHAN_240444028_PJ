public class Passenger {
    private final int passengerId;
    private final String name;     //Fields are final so passenger info does not change after creation.
    private final String flightNumber;      // We define Passengers class attributes in this part
    private final String ticketClass;       //passengerId,name,flightNumber,ticketClass,boardingGroup
    private final int boardingGroup;

    public Passenger(int passengerId, String name, String flightNumber,
                     String ticketClass, int boardingGroup) {
        this.passengerId = passengerId;
        this.name = name;     //Assigns passengerId,name,flightNumber,ticketClass,boardingGroup
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }
    public int passengerId() {   //Returns the PassengerId
        return passengerId;
    }
    public String name() {     //Returns the name
        return name;
    }

    public String flightNumber() {   // Returns the FlightNumber
        return flightNumber;
    }

    public String ticketClass() {    // Returns the TicketClass
        return ticketClass;
    }

    public int boardingGroup() {    //Returns the Boarding Group
        return boardingGroup;
    }

   public void passengerInfo(){  // This prints ınformations about passengers
       System.out.println("Passenger Id="+passengerId);
       System.out.println("Name="+name);
       System.out.println("Flight Number="+flightNumber);
       System.out.println("Ticket Class="+ticketClass);
       System.out.println("Boarding Group="+ boardingGroup);
    }
}
