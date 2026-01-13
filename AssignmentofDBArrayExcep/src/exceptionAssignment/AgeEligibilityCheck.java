package exceptionAssignment;
import java.util.Scanner;

public class AgeEligibilityCheck {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		//Enter age
		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		
		//Exception handle
		try {
			if(age <= 18) {
				throw new InvalidAgeException("NOT ELIGIBLE");
			}
			System.out.println("ELIGIBLE age: "+age);
			
		}
		catch(InvalidAgeException i) {
			i.printStackTrace();
			
		}
	}

}
class InvalidAgeException extends RuntimeException{
	public InvalidAgeException(string message) {
		
	}
}
