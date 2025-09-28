import java.util.ArrayList;
import java.util.List;

// Target interface(standard trip planning interface expected by the client)
interface TripPlanner {
    void setDestination(String destination); // Set the trip destination

    void setDuration(int duration); // Set the number of days

    void setAccommodation(String accommodation); // Set the type of accommodation

    void addActivity(String activity); // Add an activity to the trip

    void describe(); // Show the final trip plan
}

// Adaptee(class with a different interface)
class StandardTripPlanner {
    private String destination;
    private int duration;
    private String accommodation;
    private String activity;

    List<String> activities = new ArrayList<>();

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public void addActivity(String activity) {
        activities.add(activity);
    }

    public void showPlan() { // Display the trip plan
        System.out.println("Trip to " + destination + " for " + duration + " days in " + accommodation + ". Activities that you will do there: " + String.join(", ", activities));
    }
}

// Adapter(makes StandardTripPlanner compatible with the TripPlanner interface)
public class TripPlannerAdapter implements TripPlanner {
    private StandardTripPlanner standardTripPlanner = new StandardTripPlanner();

    @Override
    public void setDestination(String destination) {
        standardTripPlanner.setDestination(destination);
    }

    @Override
    public void setDuration(int duration) {
        standardTripPlanner.setDuration(duration);
    }

    @Override
    public void setAccommodation(String accommodation) {
        standardTripPlanner.setAccommodation(accommodation);
    }

    @Override
    public void addActivity(String activity) {
        standardTripPlanner.addActivity(activity);
    }

    @Override
    public void describe() {
        standardTripPlanner.showPlan();
    }
}