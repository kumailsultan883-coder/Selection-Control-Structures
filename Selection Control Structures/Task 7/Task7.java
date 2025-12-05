import java.util.Scanner;
public class Task7 {
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);
	
	System.out.print("Enter length of Rectangle 1: ");
	int l1 = input.nextInt();

	System.out.print("Enter width of Rectangle 1: ");
	int w1 = input.nextInt();

	System.out.print("Enter lenght of Rectangle 2: ");
	int l2 = input.nextInt();

	System.out.print("Enter width of Rectangle 2:  ");
	int w2 = input.nextInt();

	int area1 = (l1 * w1);
	int area2 = (l2 * w2);

	if (area1 > area2) {
	System.out.println("The area of Reactangle 1 is greater: " + area1);
	}
	else if (area2 > area1) {
	System.out.println("The area of Rectangle 2 is greater: " + area2);
	}
	else  {
	System.out.println("Both Rectangles have same areas:  " + area1);
	}
	input.close();
}
	}