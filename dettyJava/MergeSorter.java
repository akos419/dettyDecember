import java.util.Arrays;
public class MergeSorter{

	private static int[] sortArray(int[] numbers){

		for(int index=0;index<numbers.length-1;index++){
			for(int check = 0;check<numbers.length-1-index;check++){
				if (numbers[check] > numbers[check + 1]){

					numbers[check] = numbers[check] + numbers[check + 1];
					numbers[check + 1] = numbers[check] - numbers[check + 1];
					numbers[check] = numbers[check] - numbers[check + 1];
					
				}
			}
		}
	return numbers;
	}

	private static int[] mergeArray(int[] numbers1, int[] numbers2){
	int[] combinedArray = new int[numbers1.length + numbers2.length];
	
	for(int index=0;index<numbers1.length;index++){
	combinedArray[index] = numbers1[index];
	}
	
	int indexOfSecondArray = 0;
	for(int indexOfCombinedArray=numbers1.length;indexOfCombinedArray<combinedArray.length;indexOfCombinedArray++){
	combinedArray[indexOfCombinedArray] = numbers2[indexOfSecondArray];
	indexOfSecondArray++;
	}
	return combinedArray;
	}

	public static int[] mergeSorted(int[] array1, int[] array2){
	int[] sortedArray1 = sortArray(array1);
	int[] sortedArray2 = sortArray(array2);

	int[] comboOfSortedArrays = mergeArray(sortedArray1, sortedArray2);
	comboOfSortedArrays = sortArray(comboOfSortedArrays);
	return comboOfSortedArrays;
	}

	public static void main(String[] args){
	int[] array1 = {1,3,5,7,9};
	int[] array2 = {2,4,6,8,10};

	int[] result = mergeSorted(array1, array2);

	System.out.print(Arrays.toString(result));
	}
}