import java.util.Scanner;
public class Task9{
	public static void main(String[] args) {
	System.out.println("Welcome to the change counting game!");
	
	Scanner input = new Scanner(System.in);

	System.out.println("Enter the no. of coins to make exact one dollar, if you make up a complete one dollar you will win the game");
	System.out.println("Are you ready?");

	System.out.print("Enter the total no. of pennies: ");
	int pennies = input.nextInt();

	System.out.print("Enter the total no. of nickels: ");
	int nickels = input.nextInt();

	System.out.print("Enter the total no. of dimes: ");
	int dimes = input.nextInt();

	System.out.print("Enter the total no. of quarters: ");
	int quarters = input.nextInt();

	int totalcents = (pennies) + (nickels*5) + (dimes*10) + (quarters*10);

	if (totalcents == 100) {
	System.out.println("Congratulations ! You have won the game!");
	}
	else {
	System.out.println("You lost the game! sorry try next time");
	}
		input.close();
}
	}