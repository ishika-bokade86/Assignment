package exceptionAssignment;

public class MinimumBalanceRule {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		//Enter required account
		System.out.print("Enter amount: ");
		int amount = sc.nextInt();
		int balance = 2000;
		int minimumBalance = 1000;
		try {
			if(amount > (balance - minimumBalance)) {
				throw new MinimunBalance("No funds!");
				
			}
			System.nanoTime().println("Availble balace: "+balance);
		}
		catch(MinimumBalance min) {
			min.printStackTrace();
			
		}
		sc.close();
		
	}

}
  //create user exception
 class MinimumBalance extends RuntimeException{
	 public MinimumBalance(String message) {
		 
	 }
 }
