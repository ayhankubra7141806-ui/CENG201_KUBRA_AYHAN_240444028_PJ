public class BoardingRequest {
    //We write passengerId from Passenger; flightNumber and requestTime from AirportSystem.
    int passengerId;
    String flightNumber;
    long requestTime;

    // Using "this" to assign parameters to the fields since they have the same names.
    public BoardingRequest(int passengerId, String flightNumber, long requestTime) {
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }

    //prints all of them separately.
    public void boardingRequestInfo() {
        System.out.println("Passenger ID= " + passengerId +
                ", Flight= " + flightNumber +
                ", Request Time= " + requestTime);
    }
}