import javax.swing.JOptionPane;

public class CarPoolTracker {
    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Number of rides:");
        int numRides = Integer.parseInt(input);
        
        String [] driverNames = new String[numRides];
        String [] routes = new String[numRides];
        int [] rideCapacities = new int[numRides];
        int [] currentPassengers = new int[numRides];
        int [] carbonSaved = new int[numRides];
        boolean [] userJoined = new boolean[numRides];
        
        for (int i = 0; i < numRides; i++) {
        String [i] driverNames = JOptionPane.showInputDialog("Driver Name:");
        String [i] routes = JOptionPane.showInputDialog("Route:");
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

                case 1: availableRides(driverNames, routes, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 2: joinRides(driverNames, routes, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 3: ecoAlerts(driverNames, routes, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 4: personalSummary(driverNames, routes, rideCapacities, currentPassengers, carbonSaved);
                    break;
                case 5: JOptionPane.showMessageDialog(null, "Exiting");
                    break;
                default: JOptionPane.showMessageDialog(null, "Invalid Option.");
            }
        } while (choice != 5);
        System.exit(0);
    }

    public static void availableRides(
        String[] driverNames,
        String[] routes,
        int[] rideCapacities,
        int[] currentPassengers,
        int[] carbonSaved) {
        
        String output = "Available Carpool Rides";

        for (int i = 0; i < driverNames.length; i++) {

            int seatsAvailable = rideCapacities[i] - currentPassengers[i];

            output += "[" + (i + 1) + "]"
            "Driver Name: " + driverNames[i] + 
            "\nRoute: " + routes[i] +
            "\nRide Capacity: " + rideCapacities +
            "\nCurrent Passengers: " + currentPassengers +
            "\nEstimated Carbon Saved (kg): " + carbonSaved + "kg"
        }

        JOptionPane.showMessageDialog(null, 
        "Driver Name: " + driverNames + 
        "\nRoute: " + routes +
        "\nRide Capacity: " + rideCapacities +
        "\nCurrent Passengers: " + currentPassengers +
        "\nEstimated Carbon Saved (kg): " + carbonSaved + "kg" +
        "\nRide Joined (true/false): " + userJoined + 
        "Carpool Tracker",
        JOptionPane.INFORMATION_MESSAGE);

    
    }
}