import java.util.Scanner;
public class Breakfast{
	public static String toUpper(String text){

	String result = "";
	String lowerLetters = "abcdefghijklmnopqrstuvwxyz";
	String upperLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	for(int index = 0;index<text.length();index++){
		for(int lowerIndex=0;lowerIndex<lowerLetters.length();lowerIndex++){
			for(int upperIndex=0;upperIndex<upperLetters.length();upperIndex++){

			if(text.charAt(index) == upperLetters.charAt(lowerIndex)){
			result += text.charAt(index);
			}
			else if(text.charAt(index) == lowerLetters.charAt(lowerIndex)){
			result += upperLetters.charAt(lowerIndex);
			}
			break;
			}
		}
			if(text.charAt(index) == ' '){
			result += ' ';
			}
	}
	return result;
	}

	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	System.out.println("ENter a string: ");
	String test = input.nextLine();
	String result = toUpper(test);

	System.out.print(result);
	}
}x