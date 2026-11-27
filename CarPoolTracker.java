import javax.swing.JOptionPane;

public class CarPoolTracker {
    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Number of rides:");
        int numRides = Integer.parseInt(input);
        
        String [] driverNames = new String[numRides];
        String [] routeChoices = new String[numRides];
        int [] rideCapacities = new int[numRides];
        int [] currentPassengers = new int[numRides];
        int [] carbonSaved = new int[numRides];
        boolean [] userJoined = new boolean[numRides];
        
        for (int i = 0; i < numRides; i++) {
        String [i] driverNames = JOptionPane.showInputDialog("Driver Name:");
        String [i] routeChoices = JOptionPane.showInputDialog("Route:");
        int [i] rideCapacities = JOptionPane.showInputDialog("Ride Capacity:");
        int [i] carbonSaved = JOptionPane.showInputDialog("Estimated Carbon Saved (kg):" + (i + 1));
        currentPassengers[i] = 0 + ( i+ 1);
        userJoined[i] = false;
        }

        do {
            choice = Integer.parseInt(JOptionPane.showInputDialog(
                "1. Available Rides\n" +
                "2. Join Rides\n" +
                "3. Eco Alerts \n" +
                "4. Personal Summary \n" +
                "5. Exit\n\n"));
            
            switch (choice) {

                case 1: availableRides(driverNames, routeChoices, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 2: joinRides(driverNames, routeChoices, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 3: ecoAlerts(driverNames, routeChoices, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 4: personalSummary(driverNames, routeChoices, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 5: JOptionPane.showMessageDialog(null, "Exiting");
                    break;
                default: JOptionPane.showMessageDialog(null, "Invalid Choice. Please Try Again.");
            }
        } while (choice != 5);
        System.exit(0);
    }

    public static void availableRides(
        String[] drivers,
        String[] routes,
        int[] capacities,
        int[] passengers,
        int[] co2Saved) {
        
        String output = "Available Carpool Rides";

        for (int i = 0; i < drivers.length; i++) {

            int seatsAvailable = capacities[i] - passengers[i];

            output += "[" + (i + 1) + "]"
            "Driver Name: " + drivers[i] + 
            "\nRoute: " + routes[i] +
            "\nCurrent Passengers: " + passengers[i] + "/"
            + capacities[i] + " (" + seatsAvailable + " Seats Available)"
            + "\nEstimated Carbon Saved (kg): " + co2Saved[i] + "kg";
        }
        JOptionPane.showMessageDialog(null, output);
        }

    public static void joinRides(
        String[] drivers,
        String[] routes,
        int[] capacities,
        int[] passengers,
        boolean[] joined,
        int[] co2Saved) {
        
    availableRides(drivers, routes, capacities, passengers, co2Saved);

    int rideIndex = Integer.parseInt(JOptionPane.showInputDialog("Enter the ride number of your choice:"))-1;

    if (rideIndex < 0 || rideIndex >= drivers.length)
    {
        JOptionPane.showMessageDialog(null, "Invalid Selection.");
    } else if (joined[rideIndex]) {
        JOptionPane.showMessageDialog(null, "You have joined this ride.")
    } else if (passengers[rideIndex] >= capacities[rideIndex]) {
        JOptionPane.showMessageDialog(null, "This carpool is full." );
    } else {
        passengers[rideIndex]++;
        joined[rideIndex] = true;

        JOptionPane.showMessageDialog(null, "You joined "
        + drivers[rideIndex]
        + "'s ride. \nRoute: "
        + routes[rideIndex]);
    }
}
    public static void ecoAlerts(
        String[] drivers,
        String[] routes,
        int[] passengers,
        int[] co2Saved) {

    int mostActiveIndex = 0;
    int mostCo2Index = 0;

    for (int i = 1; i < drivers.length; i++) {

        if (passengers[i] > passengers[mostActiveIndex]) {
            mostActiveIndex = i;
        }
        if (co2Saved[i] > co2Saved[mostCo2Index]) {
            mostCo2Index = i;
        }
    }

    String message = "Eco Alerts:";

    if (passengers[mostActiveIndex] > 0) {
        message += "Most Popular Ride Details:\n"
        + drivers[mostActiveIndex]
        + "\nRoute: "
        + routes[mostActiveIndex]
        + "\nPassengers: "
        + passengers[mostActiveIndex];
    } else{

        message += "No passengers have joined."
    }
    message += "Most Eco-Friendly Ride: \n"
        + drivers[mostCo2Index]
        + "\nRoute: "
        + routes[mostCo2Index]
        + "\nCarbon Dioxide Saved: "
        + co2Saved[mostCo2Index] + " kg.";
        JOptionPane.showMessageDialog(null, message);
        }
public static void personalSummary(
    String[] drivers,
    String[] routes,
    int[] co2Saved,
    boolean[] joined) {

        int totalCo2Saved = 0;
        int totalJoined = 0;

        String summary = "Carpool Summary";

        for (int i = 0; i < drivers.length; i++) {

            if (userJoined[i]) {
                summary += drivers[i]
                + "\nRoute: " + routes[i]
                + "\nCO2 Saved: "
                + co2Saved[i]
                + " kg.";

                totalCo2Saved += co2Saved[i];
                totalJoined++;
            }
        }

        if (totalJoined == 0) {
            summary += "Total Rides Joined: "
            + totalJoined;
            summary += "\nTotal Estimated CO2 Saved: "
            + totalCo2Saved + " kg.";
        }

        JOptionPane.showMessageDialog(null, summary);
    
    }
}