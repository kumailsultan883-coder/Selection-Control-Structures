import java.util.Scanner;
public class Task10 {
	public static void main(String[] args) {
	Scanner input = new Scanner(System.in);
	
	System.out.println("Hello this is your Serendipity Books points counter!");
	
	System.out.print("Enter total no. of books you have purchased from the Serendipity books store?");
	int books = input.nextInt();

	if (books == 0) {
	System.out.println("You have earned zero score!");
	}
	else if (books == 1) {
	System.out.println("You have earned 5 score!");
	}
	else if (books == 2) {
	System.out.println("You have earned 15 score!");
	}
	else if (books == 3) {
	System.out.println("You have earned 30 score!");
	}
	else if (books == 4) {
	System.out.println("Congratulations you have earned 60 score!");
	}
	else {
	System.out.println("error");
	}
		input.close();
}
	}