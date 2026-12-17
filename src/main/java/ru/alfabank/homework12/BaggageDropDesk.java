package ru.alfabank.homework12;

import ru.alfabank.homework11.NotEnoughWaterExeption;

public class BaggageDropDesk {


    private String[] availableFlights;

    public BaggageDropDesk(String[] availableFlights){
        this.availableFlights = availableFlights;
    }

    public  BaggageTicket getBaggage(String passengerName,  String flightNumber, int baggageWeight)
            throws AirportServiceException{


        if (passengerName == null || passengerName.isEmpty()) {
            throw new InvalidPassengerNameException("Enter passenger name");
        }

        if (baggageWeight < 0) {
            throw new InvalidBaggageWeightException("Incorrect baggage Weight");
        }

        boolean flightFound = false;

        for (String flight : availableFlights) {
            if (flight.equals(flightNumber)) {
                flightFound = true;
                break;
            }
        }

        if (!flightFound) {
            throw new FlightNotFoundException("Flight not found");
        }


        if (baggageWeight > 23) {
            throw new OverweightBaggageException("OverWeight");
        }

        if (flightNumber.equals("AE-404")) {
            throw new BaggageTagPrintException("Printing Error");
        }

        System.out.println("Please, pay a tax for entering overly correct data");

        return new BaggageTicket(passengerName, flightNumber, baggageWeight);
    }

    public static void main(String[] args) {

        String[] flights = { "SU-123", "TK-777", "KC-909", "AE-404" };

        BaggageDropDesk testDesk1 = new BaggageDropDesk(flights);

        try {
            BaggageTicket ticket = testDesk1.getBaggage("Murlok", "SU-123", 10);
            System.out.println(ticket);

        } catch (FlightNotFoundException e) {
            System.out.println(e.getMessage());

        } catch (OverweightBaggageException e) {
            System.out.println(e.getMessage());

        } catch (BaggageTagPrintException e) {
            System.out.println(e.getMessage());

        } catch (InvalidPassengerNameException e) {
            System.out.println(e.getMessage());

        } catch (InvalidBaggageWeightException e) {
            System.out.println(e.getMessage());

        } catch (AirportServiceException e) {
            System.out.println(e.getMessage());
        }
    }
}

