import java.util.Scanner;
public class Task5 { 
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);

	System.out.print("Enter first integer: ");
	int a = input.nextInt();

	System.out.print("Enter second integer: ");
	int b = input.nextInt();

	System.out.print("Enter third integer: ");
	int c = input.nextInt();
	
	if (a==b && b==c) {
	System.out.println("3");
	}
	else if (a==b && b!=c) {
	System.out.println("2");
	}
	else if (a!=b && b!=c && c!=a) {
	System.out.println("0");
	}
}
	}