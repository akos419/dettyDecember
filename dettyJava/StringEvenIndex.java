import java.util.Scanner;
import java.util.Arrays;

public class StringEvenIndex{
	public static void main(String[] args){
	
	Scanner input = new Scanner(System.in);

	System.out.println("Enter a string: ");
	String userInput = input.nextLine();

	int lengthArray =0;
	if(userInput.length()%2 == 0){
	lengthArray = userInput.length()/2;
	}
	else{
	lengthArray = userInput.length()/2 + 1;
	}

	char[] evenIndexArray = new char[lengthArray];

	int count = 0;
	for(int index=0;index<userInput.length();index++){
		if(index%2==0){
		evenIndexArray[count] = userInput.charAt(index);
		count++;
		}
	}

	System.out.println(Arrays.toString(evenIndexArray));
	}
}