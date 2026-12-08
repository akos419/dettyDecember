import java.util.Scanner;

public class CreditCardValidation{

	public static long[] isLengthToArray(long cardNumber){
	long temp = cardNumber;
	int count = 0;
	long digit;

	while(cardNumber>0){
	digit = cardNumber%10;
	cardNumber /= 10;
	count++;
	}

	long[] arrayOfCardNumber = new long[count];

	int index = 1;
	long digit1;

	while(temp>0){
	digit1 = temp%10;
	arrayOfCardNumber[count-index] = digit1;
	temp /= 10;
	index++;
	}
	return arrayOfCardNumber;
	}

	public static boolean checkFirstDigit(long[] arrayCardNumber){
		if(arrayCardNumber.length < 2){
			return false;
		}
		return (arrayCardNumber[0] == 4 || arrayCardNumber[0] == 5 || arrayCardNumber[0] == 6 || (arrayCardNumber[0] == 3 && arrayCardNumber[1] == 7));
	}

	public static String displayFirstDigitMessage(long[] array){
	if(array[0] == 4){
		return "Visa Card";
	}
	else if(array[0] == 5){
		return "MasterCard";
	}
	else if(array[0] == 3 && array[1] == 7){
		return "American Express Cards";
	}
	else{
		return "Discover cards";
	}
	}

	public static String generalValidity(long finalCardNumber){
	long[] arrayOfFinalCardNumber = isLengthToArray(finalCardNumber);
		if(arrayOfFinalCardNumber.length<13 || arrayOfFinalCardNumber.length>16){
			return "Invalid ";
		}
		else if(checkFirstDigit(arrayOfFinalCardNumber)){
		long sumOfEven = 0L;
		long sumOfOdd = 0L;
		long digit;

			for(int index = arrayOfFinalCardNumber.length-2; index>=0; index-=2){
				digit = arrayOfFinalCardNumber[index]*2;
				if(digit > 9){
				digit -= 9;
				}
 	   		sumOfEven += digit;
			}			
			
			for(int indexOdd = arrayOfFinalCardNumber.length-1;indexOdd>=0;indexOdd -= 2){
				sumOfOdd += arrayOfFinalCardNumber[indexOdd];
			}
			long sumTotal = sumOfOdd + sumOfEven;

			if(sumTotal%10 == 0){
				return "Valid";
			}
			else { return "Invalid"; }
		}
	return "Invalid";
	}

	public static void main(String[] args){
		
	Scanner input = new Scanner(System.in);

	System.out.println("Enter your card number: ");	
	long cardNumber = input.nextLong();

	long[] arrayOfCardNumber = isLengthToArray(cardNumber);
	String result = generalValidity(cardNumber);
	
	String output = "";
	int length = arrayOfCardNumber.length;
	
	if(result.equals("Valid")){
	output = displayFirstDigitMessage(arrayOfCardNumber);
	}
	else{
	output = "Invalid Card Type";
	}

	System.out.printf("""
	Credit Card Type:  %s
	Credit Card Number: %d
	Credit Card Digit Length: %d
	Credit Card Validity Status: %s
	""",output  ,cardNumber, length, result);
	}
}