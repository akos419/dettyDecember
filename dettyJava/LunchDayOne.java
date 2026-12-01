import java.util.Scanner;

public class LunchDayOne{
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);
	int[] array = new int[1110000];
	int count = 0;

	while(true){
	System.out.println("Enter a number from 1-15: ");
	int user = input.nextInt();

	if(user>=1 && user<=15){
	array[count] = user;
	}
	else if(user == 22){
	break;
	}
	else{ System.out.println("Invalid input"); }
	count++;
	}

	for(int index = 0;index<count;index++){
		for(int star = 1;star<=array[index];star++){
		System.out.print("*");
		}
		System.out.println();
	}

	}
}