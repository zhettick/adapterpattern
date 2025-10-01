// Target interface — the interface the client expects to use
interface TripPlanner {
    void planTrip(String destination, int days); // Plan a trip with destination and duration

    void bookAccommodation(String place);       // Book accommodation for the trip

    void showFullPlan();                        // Show the final plan to the user
}

// Adaptee — existing class with a different interface
class TravelSystem {
    private String city;
    private int duration;
    private String hotelName;

    // Creates a basic trip plan
    public void createTrip(String city, int duration) {
        this.city = city;
        this.duration = duration;
        System.out.println("...Creating a trip to " + city + " for " + duration + " days...");
    }

    // Reserves accommodation
    public void reserveAccommodation(String hotelName) {
        this.hotelName = hotelName;
        System.out.println("...Reserving accommodation at: " + hotelName + " ...");
    }

    // Displays trip info
    public void displayInfo() {
        System.out.println("Final trip plan:");
        System.out.println("- Destination: " + city);
        System.out.println("- Duration: " + duration + " days");
        System.out.println("- Hotel: " + hotelName);
    }
}

// Adapter — makes TravelSystem compatible with TripPlanner interface
class TripPlannerAdapter implements TripPlanner {
    private TravelSystem travelSystem = new TravelSystem();

    // Adapts planTrip() to createTrip()
    @Override
    public void planTrip(String destination, int days) {
        travelSystem.createTrip(destination, days);
    }

    // Adapts bookAccommodation() to reserveStay()
    @Override
    public void bookAccommodation(String place) {
        travelSystem.reserveAccommodation(place);
    }

    // Adapts showFullPlan() to displayItinerary()
    @Override
    public void showFullPlan() {
        travelSystem.displayInfo();
    }
}