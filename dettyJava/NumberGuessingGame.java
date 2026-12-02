import java.util.Scanner;

public class NumberGuessingGame{
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);

	int answer = 1901;
	
	System.out.println("Try and guess the secret number: ");
	int user_guess = input.nextInt();

	if(user_guess==answer){
	System.out.println("You have defied all odds and gotten the answer on first try");
	}
	else{
		while(true){
			if(user_guess>answer){
			System.out.println("Guess lower broski, your guess is too high");
			}
			else if(user_guess<answer){
			System.out.println("Guess higher broski, your guess is too low");
			}
			else if(user_guess==answer){
			System.out.println("You have defied all odds and gotten the answer");
			break;
			}
			System.out.println("Try again my guy: ");
			user_guess = input.nextInt();
		}
	}


	}	
}