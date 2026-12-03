import java.util.Arrays;
public class DuplicateRemoval{

	public static int[] removeDuplicateIn(int[] numbers){

	int[] duplicate = new int[numbers.length];

	int counter = 0;
	for(int index=0;index<numbers.length;index++){
		for(int parIndex = 0;parIndex<numbers.length;parIndex++){
		if(duplicate[parIndex] == numbers[index]){
		break;
		}
		if(parIndex == duplicate.length-1){
		duplicate[counter] = numbers[index];
		counter++;
		}
		}
	}
	
	int[] trueDuplicate = new int[counter];

	for(int index=0;index<trueDuplicate.length;index++){
	trueDuplicate[index] = duplicate[index];
	}
	return trueDuplicate;
	}

	public static void main(String[] args){
	int[] test = {1,2,2,3,1};

	int[] result = removeDuplicateIn(test);

	System.out.println(Arrays.toString(result));
	}
}

