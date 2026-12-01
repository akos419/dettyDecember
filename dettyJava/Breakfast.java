import java.util.Scanner;
public class Breakfast1{
	public static String toUpper(String text){

	String result = "";
	String lowerLetters = "abcdefghijklmnopqrstuvwxyz";
	String upperLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	for(int index = 0;index<text.length();index++){
	int lowerIndex = 0;
	int upperIndex = 0;
		for(lowerIndex=0;lowerIndex<lowerLetters.length();lowerIndex++){
			if(text.charAt(index) == lowerLetters.charAt(lowerIndex)){
			result += upperLetters.charAt(lowerIndex);
			break;
			}
			for(upperIndex=0;upperIndex<upperLetters.length();upperIndex++){

			if(text.charAt(index) == upperLetters.charAt(upperIndex)){
			result += text.charAt(index);
			break;
			}
			}

		}
			if(text.charAt(index) == ' '){
			result += ' ';
			}
			if(lowerIndex==26 && upperIndex == 26){
				result += text.charAt(index);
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
}
