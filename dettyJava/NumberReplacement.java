import java.util.Arrays;
public class NumberReplacement{
	public static boolean[] replaceNumber(int[] numbers){
	
	boolean[] replacement = new boolean[numbers.length];

	for(int index=0;index<replacement.length;index++){
		if(numbers[index]%2==0){
		replacement[index] = true;
		}
		else{	
		replacement[index] = false;
		}
	}
	return replacement;
	}

	public static void main(String[] args){
	int[] tests = {12,1,3,4,66,7};

	boolean[] result = replaceNumber(tests);

	System.out.print(Arrays.toString(result));
	}
}