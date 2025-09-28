public class Main {
    public static void main(String[] args) {
        TripPlanner tripPlanner = new TripPlannerAdapter();
        tripPlanner.setDestination("Paris");
        tripPlanner.setDuration(6);
        tripPlanner.setAccommodation("Hotel");

        tripPlanner.addActivity("city tour");
        tripPlanner.addActivity("museum visit");
        tripPlanner.addActivity("shopping");

        tripPlanner.describe();
    }
}