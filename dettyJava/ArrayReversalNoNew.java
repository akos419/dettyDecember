import java.util.Arrays;
public class ArrayReversalNoNew{
	public static int[] reverseArray(int[] numbers){
	
	for(int index = 0;index<numbers.length/2;index++){
	int temporaryHolder = numbers[index];

	numbers[index] = numbers[numbers.length-1-index];
	numbers[numbers.length-1-index] = temporaryHolder;
	}
	return numbers;
	}

	public static void main(String[] args){
	int[] collection = {900,12,34,506,800};

	int[] result = reverseArray(collection);
	System.out.println(Arrays.toString(result));
	}
}


