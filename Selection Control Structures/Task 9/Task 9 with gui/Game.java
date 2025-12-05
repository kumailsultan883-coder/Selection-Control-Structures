import javax.swing.JOptionPane;

public class Game {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, 
            "Welcome to the Change Counting Game!\n" +
            "Enter the number of coins to make exactly one dollar.\n" +
            "If you make exactly one dollar, you win the game!");

        // Get user inputs
        int pennies = Integer.parseInt(JOptionPane.showInputDialog("Enter the total number of pennies:"));
        int nickels = Integer.parseInt(JOptionPane.showInputDialog("Enter the total number of nickels:"));
        int dimes = Integer.parseInt(JOptionPane.showInputDialog("Enter the total number of dimes:"));
        int quarters = Integer.parseInt(JOptionPane.showInputDialog("Enter the total number of quarters:"));

        // Calculate total cents
        int totalCents = (pennies) + (nickels * 5) + (dimes * 10) + (quarters * 25);

        // Show result
        if (totalCents == 100) {
            JOptionPane.showMessageDialog(null, "🎉 Congratulations! You made exactly one dollar!");
        } else if (totalCents < 100) {
            JOptionPane.showMessageDialog(null, 
                "Your total is " + totalCents + " cents.\nThat’s less than one dollar.");
        } else {
            JOptionPane.showMessageDialog(null, 
                "Your total is " + totalCents + " cents.\nThat’s more than one dollar.");
        }
    }
}
