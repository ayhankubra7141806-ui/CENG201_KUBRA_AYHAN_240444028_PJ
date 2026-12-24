//Class representing a passenger boarding record.
public class BoardingRecord {
    // This is unique, immutable identifier for the passenger in the boarding flow
    private final int passengerId;
    // It Holds the flight code tied to this record; stays fixed for the object's lifetime
    private final String flightNumber;
    // It Captures the exact request moment in milliseconds (for chronological ordering and queue analysis)
    private final long requestTime;

    // We write a Constructor to initialize a BoardingRecord instance.
    public BoardingRecord(int passengerId,String flightNumber,long requestTime){
        this.passengerId=passengerId;  //Assigns incoming passengerId to the instance field.
        this.flightNumber=flightNumber;  //Stores the flight number in the instance field
        this.requestTime=requestTime;  // stores the request time in the instance field

    }
    //Returns the passenger ID
    public int passengerId() {
        return passengerId; }
    //Returns the flight number
    public String flightNumber() {
        return flightNumber; }
    //Returns the request timestamp
    public long requestTime() {
        return requestTime;}

    //Formats record fields into a single readable string
    public String callRecord() {
        return "Passenger ID= "+passengerId+
                "Flight= "+flightNumber+
                "Request Time= "+requestTime;
    }
        }
