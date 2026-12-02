import java.util.Scanner;

public class PrimeNumberLunch{
	public static void main(String[] args){

	Scanner input = new Scanner(System.in);
	
	System.out.println("Enter a number: ");
	int userInput = input.nextInt();

	int primeCounter = 0;
	for(int factor=1;factor<=userInput;factor++){
	if(userInput%factor==0){
	primeCounter++;
	}
	}
	if(primeCounter==2){
	System.out.println("This number is a prime number");
	}

	for(int count=2;count<=userInput;count++){
		if(count==2){
		System.out.println(count);
		}
		else{
			for(int prime = 2;prime<count;prime++){
				if(count%prime==0){ break; }
				else if(prime==count-1){
				System.out.println(count);
				}
			}
		}
	}

	}
}