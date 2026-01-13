package exceptionAssignment;
import java.util.Scanner;

public class InvalidLoginAttempts {
	public static void(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		//correct password set
		//final --> not change the value
		final int correctPassword = 1234;
		int attempts =0;
		
		//condition infinite loop --> while loops
		while(true) {
			try {
				System.out.print("Enter Password: ");
				int pass = sc.nextInt();
				
				//condition correction and pass are same the excute
				if(pass == correctPassword ) {
					System.out.println("PROCEED! ");
					
				}
				else {
					attempts++;
					System.out.println("Invalid password: "+pass);
				}
				if(attempts == 3) {
					throw new loginAttemptsExceededException("Account locked");
				}
			}
			catch(LoginAttemptsExceededException 1) {
				1.printStackTrace();
				
				
			}
			sc.close();
		}
	}
}
 class LoginAttemptsExceededException extends RuntimeException{
	 public LoginAttemptsExceededException(String msg) {
		 super(msg);
		 
	 }
 }
