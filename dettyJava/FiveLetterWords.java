import java.util.Scanner;
import java.util.Arrays;

public class FiveLetterWords{
	public static void main(String[] args){

	Scanner input = new Scanner(System.in);

	System.out.println("Enter a sentence: ");	
	String userInput = input.nextLine();

	char[] characters = new char[userInput.length()];

	for(int index=0;index<characters.length;index++){
	characters[index] = userInput.charAt(index);
	}
	System.out.println(Arrays.toString(characters));

	int fiveLetterCount = 0;
	int count = 0;
	for(int letter=0;letter<characters.length;letter++){
		if(characters[letter] != ' '){
		count++;
		}
		else{ 
		if(count>=5){
		fiveLetterCount++;
		}
		count = 0;
		}
	}
	if(count>=5){
		fiveLetterCount++;
	}

	System.out.println("There are " + fiveLetterCount + " words with 5 or more letters");
	}
}