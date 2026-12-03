public class Fibonacci{
	public static void main(String[] args){
	
	int firstNumber = 0;
	int secondNumber = 1;

	System.out.printf("%d%n%d%n", firstNumber, secondNumber);

	int nextNumber = firstNumber + secondNumber;

	while(nextNumber<100){
	System.out.println(nextNumber);
	firstNumber = secondNumber;
	secondNumber = nextNumber;

	nextNumber = firstNumber + secondNumber;
	}
	}
}