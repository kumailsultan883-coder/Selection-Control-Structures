import java.util.Scanner;
public class Task4{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter first integer: ");
	int x = sc.nextInt();

	System.out.println("Enter second integer: ");
	int y = sc.nextInt();

	System.out.println("Enter third integer:  ");
	int z = sc.nextInt();

	if (x>z && y>z){
	System.out.println("Smallest interger is: " + z);
	}
	
	 else if (x>y && z>y ){
	System.out.println("Smallest integer is: " + y);
	}
	
	else if (z>x && y>x){
	System.out.println("Smallest integer is: " + x);
	}
}
	}
		
	