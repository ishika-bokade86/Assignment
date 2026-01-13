package exceptionAssignment;
import java.util.scanner;

 public class TransactionLimitExceededException {
	public static void main(String[]args) {
			int daily_limit= 50000;
			int amount = 900000;
			int daily_total = 0;
			try {
				 // condition
			if(daily_total+ amount >daily_limit) {
				// exception
				throw new InvalidAgeExp ("Transaction Failed!");
				
			}

			// normal flow
			System.out.println("Transaction Successful!. amount: " + amount);
			System.out.println("Today's total: " + daily_total);
			 }
			    catch( Exception  ob) {
			    	
			    	ob.printStackTrace();
			    }

				}		
		}
		
	class TransactionLimitExceededExp extends RuntimeException{
		
		public TransactionLimitExceededExp (String msg) {
			super(msg);
			
		}
		
		
		
		
	}
	

}
