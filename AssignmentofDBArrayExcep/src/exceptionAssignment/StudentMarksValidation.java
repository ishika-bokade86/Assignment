package exceptionAssignment;
import java.util.Scanner;
 
class InvalidMarksException extends RuntimrException{
	public InvalidMarksException(String msg)
	      super(msg);
   } 
}

public class StudentMarksValidation {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		
		//Enter your marks
		System.out.print("Enter Marks:  ");
		int marks = sc.nextInt();
		
		//check
		try {
			//condition--> if marks is less than zero or marks greater than 100
			//then throw error
			if(marks < 0 || marks > 100 ) {
				throw new InvalidMarksException("INVALID MARKS!");
			}
			System.out.println("SAVED SUCCESFULLY");
		}
		catch(InvalidMarksException i) {
			i.printStackTrace();
			
		}
		sc.close();
	}

}
