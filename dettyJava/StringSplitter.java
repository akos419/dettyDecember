import java.util.Arrays;
import java.util.Scanner; 

public class StringSplitter{
	public static String[] splitString(String text){

	char[] characters = new char[text.length()];

	int count = 0;
	for(int index=0;index<characters.length;index++){
	characters[index] = text.charAt(index);
		if(text.charAt(index) == ' '){
		count++;
		}
	}

	String[] split = new String[count+1];

	int counter = 0;
	for(int index=0;index<split.length;index++){
	String word = "";
		for(int letter = counter;letter<characters.length;letter++){
			if(characters[counter] != ' '){
			word += characters[counter];
			counter++;
			}
			else  {counter++; break;}		
		}
	split[index] = word;
	}
	return split;
	}

	public static void main(String[] args){
	Scanner input = new Scanner(System.in);

	System.out.println("Enter a sentence: ");
	String userInput = input.nextLine();
	
	String[] result = splitString(userInput);

	System.out.println(Arrays.toString(result)); 
	}
}