import javax.swing.JOptionPane;

public class CarPoolTracker {
    public static void main(String[] args) {

        int numRides;

        try {
            String input = JOptionPane.showInputDialog("Number of rides:");
            numRides = Integer.parseInt(input);
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid. Please enter a whole number.");
            return;
        }

        if (numRides <= 0) {
            JOptionPane.showMessageDialog(null, "Invalid. Please enter at least one ride.");
            return;
        }

        String[] driverNames = new String[numRides];
        String[] routeChoices = new String[numRides];
        int[] rideCapacities = new int[numRides];
        int[] currentPassengers = new int[numRides];
        int[] carbonSaved = new int[numRides];
        boolean[] userJoined = new boolean[numRides];

        // Collect ride information
        for (int i = 0; i < numRides; i++) {
            driverNames[i] = JOptionPane.showInputDialog("Driver Name:");
            routeChoices[i] = JOptionPane.showInputDialog("Route:");

        try {
            rideCapacities[i] = Integer.parseInt(
                JOptionPane.showInputDialog("Ride Capacity:")
            );
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
            "Invalid. Please enter a whole number.");
            return;
        }
            
        try {
            carbonSaved[i] = Integer.parseInt(
                JOptionPane.showInputDialog("Estimated Carbon Saved (kg):")
            );
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
            "Invalid. Please enter a whole number.");
            return;
        }

            currentPassengers[i] = 0;
            userJoined[i] = false;
        }

        int choice;

        do {
            choice = Integer.parseInt(JOptionPane.showInputDialog(
                "1. Available Rides\n" +
                "2. Join Rides\n" +
                "3. Eco Alerts\n" +
                "4. Personal Summary\n" +
                "5. Exit\n\n"
            ));

            switch (choice) {

                case 1:
                    availableRides(driverNames, routeChoices,
                        rideCapacities, currentPassengers, carbonSaved);
                    break;

                case 2:
                    joinRides(driverNames, routeChoices,
                        rideCapacities, currentPassengers,
                        userJoined, carbonSaved);
                    break;

                case 3:
                    ecoAlerts(driverNames, routeChoices,
                        currentPassengers, carbonSaved);
                    break;

                case 4:
                    personalSummary(driverNames, routeChoices,
                        carbonSaved, userJoined);
                    break;

                case 5:
                    JOptionPane.showMessageDialog(null, "Exiting");
                    break;

                default:
                    JOptionPane.showMessageDialog(null,
                        "Invalid Choice. Please Try Again.");
            }

        } while (choice != 5);
    }

    public static void availableRides(
        String[] drivers,
        String[] routes,
        int[] capacities,
        int[] passengers,
        int[] co2Saved) {

        String output = "Available Carpool Rides\n\n";

        for (int i = 0; i < drivers.length; i++) {

            int seatsAvailable = capacities[i] - passengers[i];

            output += "[" + (i + 1) + "]\n"
                + "Driver Name: " + drivers[i]
                + "\nRoute: " + routes[i]
                + "\nCurrent Passengers: " + passengers[i]
                + "/" + capacities[i]
                + "\nSeats Available: " + seatsAvailable
                + "\nEstimated Carbon Saved: "
                + co2Saved[i] + " kg\n\n";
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

        int rideIndex;
        
        try {
            rideIndex = Integer.parseInt(
            JOptionPane.showInputDialog("Enter the ride number of your choice:")
        ) - 1;
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Invalid. Please enter a whole number.");
            return;
        }

        if (rideIndex < 0 || rideIndex >= drivers.length) {
            JOptionPane.showMessageDialog(null, "Invalid Selection.");

        } else if (joined[rideIndex]) {
            JOptionPane.showMessageDialog(null,
                "You have already joined this ride.");

        } else if (passengers[rideIndex] >= capacities[rideIndex]) {
            JOptionPane.showMessageDialog(null,
                "This carpool is full.");

        } else {
            passengers[rideIndex]++;
            joined[rideIndex] = true;

            JOptionPane.showMessageDialog(null,
                "You joined " + drivers[rideIndex]
                + "'s ride.\nRoute: " + routes[rideIndex]);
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

        String message = "Eco Alerts:\n\n";

        if (passengers[mostActiveIndex] > 0) {
            message += "Most Popular Ride Details:\n"
                + drivers[mostActiveIndex]
                + "\nRoute: " + routes[mostActiveIndex]
                + "\nPassengers: " + passengers[mostActiveIndex] + "\n\n";
        } else {
            message += "No passengers have joined.\n\n";
        }

        message += "Most Eco-Friendly Ride:\n"
            + drivers[mostCo2Index]
            + "\nRoute: " + routes[mostCo2Index]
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

        String summary = "Carpool Summary\n\n";

        for (int i = 0; i < drivers.length; i++) {

            if (joined[i]) {
                summary += drivers[i]
                    + "\nRoute: " + routes[i]
                    + "\nCO2 Saved: " + co2Saved[i] + " kg\n\n";

                totalCo2Saved += co2Saved[i];
                totalJoined++;
            }
        }

        if (totalJoined == 0) {
            summary += "You have not joined any rides.\n\n";
        }

        summary += "Total Rides Joined: " + totalJoined;
        summary += "\nTotal Estimated CO2 Saved: "
            + totalCo2Saved + " kg.";

        JOptionPane.showMessageDialog(null, summary);
    }
}
