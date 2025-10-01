public class Main {
    public static void main(String[] args) {
        TripPlanner tripPlanner = new TripPlannerAdapter();

        tripPlanner.planTrip("Paris", 5);
        tripPlanner.bookAccommodation("Eiffel Hotel");
        tripPlanner.showFullPlan();
    }
}