import java.util.Scanner;

public class AtmSimulator{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);

			int choice = 0;
			int balance = 1000;
			int deposit;
			int withdraw;

			while(choice!=4){
	System.out.println("""
	CHoose an option:
	-----------ATM MACHINE------------
	1.Deposit
	2.Withdraw
	3.Check balance
	4.Exit
	""");
	choice = input.nextInt();
			
			switch(choice){
				case 1:
					System.out.println("How much do you want to deposit: ");
					deposit = input.nextInt();
					balance += deposit;
					System.out.println("Deposit successful!!");
					break;
				case 2:
					System.out.println("How much do you want to withdraw: ");
					withdraw = input.nextInt();
						if (withdraw<=balance){
							balance -= withdraw;
							System.out.println("Withdrawal Successful!!");
							}
						else{
						      System.out.println("Insufficient Balance");
						}
					break;
				case 3:
					System.out.println("Your balance is "+ balance + " Naira");
					break;
				case 4:
					System.out.println("\nExiting Application...");
					break;
			}
			}
	}
}

		