import java.util.Scanner;
public class Task8{
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter day in numeric: ");
	int day = input.nextInt();

	System.out.print("Enter month in numeric: ");
	int month = input.nextInt();

	System.out.print("Enter a year: ");
	int year = input.nextInt();

	if (year == (day*month)) {
	System.out.print("This date is a magic date");
	}
	else {
	System.out.print("This date is not a magic date");
	}
}
	}