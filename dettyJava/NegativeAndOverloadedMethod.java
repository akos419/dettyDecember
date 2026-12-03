public class NegativeAndOverloadedMethod{
	public static int negativeCounting(int[] numbers){
	int negativeCounter = 0;

	for(int index=0;index<numbers.length;index++){
		if(numbers[index]<0){
		negativeCounter++;
		}
	}
	return negativeCounter;
	}

	public static int secondLargest(int[] numbers){
	int largest = numbers[0];
	int secondLargest = numbers[0];

	for(int index = 1;index<numbers.length;index++){
		if(numbers[index]>largest){
		secondLargest = largest;
		largest = numbers[index];
		}
	}
	return secondLargest;
	}		
	
	public static int secondLargest(int first, int second, int... numbers){

	int[] totalNumbers = new int[numbers.length+2];
	totalNumbers[0] = first;
	totalNumbers[1] = second;

	for(int index = 0;index<numbers.length;index++){
	totalNumbers[index+2] = numbers[index];
	}	
	return secondLargest(totalNumbers);
	}	

	public static void main(String[] args){
	int[] test = {-1,2,3,-5,-6,-7};

	int result = negativeCounting(test);
	int result1  = secondLargest(test);
	int result2 = secondLargest(-1,2,3,-5,-6,-7);

	System.out.println("There are " + result + " negative numbers in the array");
	System.out.println("The second largest number in the array is " + result1);
	System.out.println("The second largest number in those numbers is " + result2);
	}
}