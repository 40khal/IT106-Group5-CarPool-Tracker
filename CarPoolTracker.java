import javax.swing.JOptionPane;

public class CarPoolTracker {
    public static void main(String[] args) {
        String input = JOptionPane.showInputDialog("Number of rides:");
        int numRides = Integer.parseInt(input);
        
        String [] driverNames = JOptionPane.showInputDialog("Driver name:");
        String [] routes = JOptionPane.showInputDialog("Route:");
        int [] rideCapacities = JOptionPane.showInputDialog("Ride capacity:");
        int [] currentPassengers = JOptionPane.showInputDialog("Current number of Passengers:");
        int [] carbonSaved = JOptionPane.showInputDialog("Carbon saved:");
        int [] userJoined = JOptionPane.showInputDialog(":");
        
        for (int i = 0; i < numRides; i++) {

        }
    }
}